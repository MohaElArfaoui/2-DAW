
# 1. Imagen base de Node.js
FROM node:18-alpine

# 2. Directorio de trabajo dentro del contenedor
WORKDIR /app

# 3. Copiar los archivos de configuración de npm
COPY package*.json .

# 4. Instalar las dependencias
RUN npm install --omit=dev

# 5. Copiar el código de la aplicación
COPY app.js .

# 6. Indicar el puerto que utiliza la aplicación
EXPOSE 5000

# 7. Ejecutar la aplicación
CMD ["npm", "start"]
