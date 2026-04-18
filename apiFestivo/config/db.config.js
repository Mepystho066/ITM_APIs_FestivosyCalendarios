/*
 * Configuración de Base de Datos
 * Soporta configuración local y entornos de contenedores (Docker)
*/

module.exports = {
    SERVER: process.env.DB_HOST || '172.17.0.1',
    PORT: process.env.DB_PORT || 27017,
    DATABASE: process.env.DB_NAME || 'festivos',
    USER: process.env.DB_USER || '',
    PASSWORD: process.env.DB_PASSWORD || '',

    get url() {
        const auth = this.USER && this.PASSWORD
            ? `${this.USER}:${this.PASSWORD}@`
            : '';

        return `mongodb://${auth}${this.SERVER}:${this.PORT}/${this.DATABASE}?authSource=admin`;
    }
};