const express = require('express');
const mongoose = require('mongoose');
const app = express();

// CONFIGURACIÓN: La app escucha en el puerto 5000
const PORT = 5000;

// CONEXIÓN BBDD: Busca un host llamado 'inventory-db'
mongoose.connect('mongodb://inventory-db:27017/almacen')
  .then(() => console.log('Conectado a MongoDB...'))
  .catch(err => console.error('Error de conexión:', err));

// MODELO DE DATOS
const Product = mongoose.model('Product', new mongoose.Schema({
  name: String,
  price: Number,
  stock: Number
}));

// RUTA PRINCIPAL: Muestra el inventario en HTML
app.get('/', async (req, res) => {
  const products = await Product.find();
  let html = `
    <h1>StockManager v1.0</h1>
    <a href="/add"><button>+ Generar Producto Aleatorio</button></a>
    <hr>
    <table border="1" cellpadding="10">
      <tr><th>Producto</th><th>Precio</th><th>Stock</th></tr>
      ${products.map(p => `<tr><td>${p.name}</td><td>${p.price}€</td><td>${p.stock} u.</td></tr>`).join('')}
    </table>
  `;
  res.send(html);
});

// RUTA PARA AÑADIR DATOS (Simula entrada de stock)
app.get('/add', async (req, res) => {
  const items = ['Laptop Gamer', 'Ratón USB', 'Teclado Mecánico', 'Monitor 24"', 'Cable HDMI'];
  const randomItem = items[Math.floor(Math.random() * items.length)];
 
  await Product.create({
    name: randomItem,
    price: Math.floor(Math.random() * 500) + 10,
    stock: Math.floor(Math.random() * 100)
  });
  res.redirect('/');
});
app.listen(PORT, () => console.log(`Servidor StockManager iniciado en puerto ${PORT}`));
