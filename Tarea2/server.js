const express = require('express');
const sqlite3 = require('sqlite3').verbose();
const bcrypt = require('bcryptjs');

const app = express();
app.use(express.json());

// Configuración de la Base de Datos SQLite
const db = new sqlite3.Database('./users.db');
db.run("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY, username TEXT UNIQUE, password TEXT)");

// 1. GET / Verificar estado
app.get('/', (req, res) => {
    res.status(200).json({ status: "API activa", message: "Listo para la Práctica 2" });
});

// 2. POST / Registro
app.post('/registro', async (req, res) => {
    const { username, password } = req.body;
    const hashedPassword = await bcrypt.hash(password, 10);

    db.run(
        "INSERT INTO users (username, password) VALUES (?, ?)", [username, hashedPassword], 
        (err) => {
            if (err) return res.status(400).json({ error: "El usuario ya existe o hay un error" });
        res.status(201).json({ message: "Usuario registrado con éxito" });
    });
});

// 3. POST / Login
app.post('/login', (req, res) => {
    const { username, password } = req.body;

    db.get("SELECT * FROM users WHERE username = ?", [username], async (err, user) => {
        if (err || !user) return res.status(401).json({ error: "Credenciales inválidas" });

        const match = await bcrypt.compare(password, user.password);
        if (match) {
            res.json({ message: "Login exitoso", user: { id: user.id, username: user.username } });
        } else {
            res.status(401).json({ error: "Credenciales inválidas" });
        }
    });
});

const PORT = 5000;
app.listen(PORT, '0.0.0.0', () => console.log(`Servidor en puerto ${PORT}`));