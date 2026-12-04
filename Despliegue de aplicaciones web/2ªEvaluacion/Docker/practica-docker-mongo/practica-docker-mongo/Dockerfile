# 1. Usamos una imagen base oficial de Node (versión ligera Alpine)
FROM node:18-alpine
# 2. Creamos una carpeta dentro del contenedor para nuestra app
WORKDIR /app
# 3. Copiamos el package.json primero
COPY package.json .
# 4. Instalamos las dependencias dentro del contenedor
RUN npm install
# 5. Copiamos el resto de nuestro código (server.js)
COPY . .
# 6. Le decimos al mundo que nuestra app usa el puerto 8080
EXPOSE 8080
# 7. El comando para arrancar la app
CMD ["npm", "start"]
