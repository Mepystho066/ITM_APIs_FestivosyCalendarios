const express = require('express');
const conexionDB= require('./repository/db')
const swaggerConfig = require('./config/swagger');
const calendario = require('./routes/festivos.route')


class App{
    constructor(){
        this.app = express();
        this.port = process.env.port || 3000;
        this._conexionDB();
        this._middlewares();
        this._configDocument();
        this._routes();
        this._errorsController();
    };
    _configDocument(){
        swaggerConfig.config(this.app)
    };
    async _routes(){
        this.app.get('/',(req,res) => res.json({
            estado:"Online",
            rutas:{"/api/festivos/":""}
        }));
        this.app.use('/api/festivos',calendario)
    };
    async _conexionDB() {
        try {
            await conexionDB.connection();
        } catch (error) {
            console.error("Fallo crítico: No se pudo iniciar la base de datos.");
            process.exit(1);
        }
    };
    _middlewares() {
        this.app.use(express.json());
        this.app.use(express.urlencoded({ extended: true }));
    }
    _errorsController() {
        this.app.use((req, res) => {
            res.status(404).json({ mensaje: "Ruta no encontrada" });
        });
    }
    lisening(){
        this.app.listen(this.port,()=>{
            console.log(`API Calendario festivo corriendo en http://0.0.0.0:${this.port}`);
        });
    };
}
module.exports = new App();
