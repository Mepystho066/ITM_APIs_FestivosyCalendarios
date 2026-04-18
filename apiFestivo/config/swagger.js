const swaggerJsDoc = require('swagger-jsdoc');
const swaggerUi = require('swagger-ui-express');

class SwaggerConfig {
    constructor() {
        this.puerto = process.env.PORT || 3000;
        this.options = {
            definition: {
                openapi: '3.0.0',
                info: {
                    title: 'API Calendario Feriados',
                    version: '1.0.0',
                    description: 'Calendario de dias feriados de Colombia',
                },
                servers: [
                    {
                        url: `http://0.0.0.0:${this.puerto}`,
                        description: 'Servidor Local de Pruebas'
                    },
                ],
            },
            apis: ['./src/routes/*.js', './routes/*.js'], 
        };
        this.spec = swaggerJsDoc(this.options);
    };

    /**
     * @param {express.Application} app 
     */

    config(app) {
        app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(this.spec));
        console.log(`📖 Documentación Swagger disponible en: http://0.0.0.0:${this.puerto}/api-docs`);
    };
}

module.exports = new SwaggerConfig();