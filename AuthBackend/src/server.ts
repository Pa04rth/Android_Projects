
import "dotenv/config";
import express from "express";
import argon2 from "argon2";
import jwt from "jsonwebtoken";
import {prisma} from "./lib/prisma";

const app = express();
const PORT = Number(process.env.PORT) || 3000;
const JWT_SECRET = process.env.JWT_SECRET;
if (!JWT_SECRET) {
    throw new Error("JWT_SECRET is missing from .env");
}
app.use(express.json());

app.get("/", (req, res) => {
    res.send("Authentication Backend is Running!");
});

app.get("/db-test" ,async (req,res)=>{
    try {
        const count = await prisma.user.count();
        res.json({
            message: "Neon Connected !",
            totalUsers : count
        })
    } catch (error) {
        console.error(error);
        res.status(500).json({
            message:"Database connection failed !"
        });
    }
});
// SIGNUP API
app.post("/signup", async (req, res) => {
    try {
        const { name, email, password } = req.body ?? {};

        // Validate input
        if (
            typeof name !== "string" ||
            typeof email !== "string" ||
            typeof password !== "string" ||
            !name.trim() ||
            !email.trim() ||
            !password
        ) {
            return res.status(400).json({
                message: "Name, email and password are required"
            });
        }

        const normalizedEmail = email.trim().toLowerCase();

        if (password.length < 8) {
            return res.status(400).json({
                message: "Password must contain at least 8 characters"
            });
        }

        // Check whether email already exists
        const existingUser = await prisma.user.findUnique({
            where: {
                email: normalizedEmail
            }
        });

        if (existingUser) {
            return res.status(409).json({
                message: "Email is already registered"
            });
        }

        // Hash password
        const hashedPassword = await argon2.hash(password, {
            type: argon2.argon2id
        });

        // Save user in Neon through Prisma
        const user = await prisma.user.create({
            data: {
                name: name.trim(),
                email: normalizedEmail,
                passwordHash: hashedPassword
            }
        });

        // Generate login token
        const token = jwt.sign(
            { sub: user.id },
            JWT_SECRET,
            { expiresIn: "1h" }
        );

        return res.status(201).json({
            message: "Signup successful",
            token,
            user: {
                id: user.id,
                name: user.name,
                email: user.email
            }
        });

    } catch (error) {
        console.error("Signup error:", error);

        return res.status(500).json({
            message: "Something went wrong during signup"
        });
    }
});

// SIGNIN API
app.post("/signin", async (req, res) => {
    try {
        const { email, password } = req.body ?? {};

        if (
            typeof email !== "string" ||
            typeof password !== "string" ||
            !email.trim() ||
            !password
        ) {
            return res.status(400).json({
                message: "Email and password are required"
            });
        }

        const normalizedEmail = email.trim().toLowerCase();

        // Find user in database
        const user = await prisma.user.findUnique({
            where: {
                email: normalizedEmail
            }
        });

        if (!user) {
            return res.status(401).json({
                message: "Invalid email or password"
            });
        }

        // Compare entered password with stored hash
        const passwordMatches = await argon2.verify(
            user.passwordHash,
            password
        );

        if (!passwordMatches) {
            return res.status(401).json({
                message: "Invalid email or password"
            });
        }

        // Generate JWT
        const token = jwt.sign(
            { sub: user.id },
            JWT_SECRET,
            { expiresIn: "1h" }
        );

        return res.status(200).json({
            message: "Signin successful",
            token,
            user: {
                id: user.id,
                name: user.name,
                email: user.email
            }
        });

    } catch (error) {
        console.error("Signin error:", error);

        return res.status(500).json({
            message: "Something went wrong during signin"
        });
    }
});

app.listen(PORT, "0.0.0.0", () => {
    console.log(`Server running on port ${PORT}`);
});
