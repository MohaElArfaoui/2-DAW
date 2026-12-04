const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 8080;
// Fíjate que NO usamos 'localhost'. Usamos 'mongo-db'.
// ¿Por qué? Porque 'mongo-db' será el nombre del servicio en el docker-compose.
// Docker tiene un DNS interno que resuelve ese nombre a la IP del contenedor.
const connectionString = 'mongodb://mongo-db:27017/test';
// Intentamos conectar a MongoDB
mongoose.connect(connectionString)
    .then(() => console.log('¡Conectado a MongoDB exitosamente!'))
    .catch(err => console.error('Error conectando a Mongo:', err));
// Definimos un esquema simple (una "tabla" de visitas)
const VisitSchema = new mongoose.Schema({ date: Date });
const Visit = mongoose.model('Visit', VisitSchema);
app.get('/', async (req, res) => {
    // Guardamos una nueva visita cada vez que alguien entra
    await Visit.create({ date: new Date() });
    // Contamos cuántas hay
    const count = await Visit.countDocuments();
    res.send(`<h1>¡Hola Clase!</h1><p>Esta página ha sido visitada <b>${count}</b> veces.</p>`);
});
app.listen(PORT, () => {
    console.log(`Servidor escuchando en el puerto ${PORT}`);
});
