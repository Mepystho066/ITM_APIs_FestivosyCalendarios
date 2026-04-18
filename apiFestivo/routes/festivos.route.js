const express = require('express')
const festivosController = require('../controllers/festivos.controller')
const validator = require('../validators/festivos.validator')

class CiudadRutas {
    constructor(){  
        this.router = express.Router();
        this._configRoutes();
    }
    _configRoutes(){
        
        /**
        * @swagger
        * /obtener/{año}:
        *  get: 
        *   summary: Lista las fechas de ese año
        *   parameters:
        *    - in: path
        *      name: año
        *      required: true
        *      schema:
        *       type: integer
        */
        this.router.get('/obtener/:año',async (req,res)  => await  festivosController.obtenerFestivos(req, res));
    
        /**
        * @swagger
        * /verificar/{año}/{mes}/{dia}:
        *  get: 
        *   summary: Verificar si una fecha es festiva
        *   parameters:
        *    - in: path
        *      name: año
        *      required: true
        *      schema:
        *       type: integer
        *    - in: path
        *      name: mes
        *      required: true
        *      schema:
        *       type: integer
        *    - in: path
        *      name: dia
        *      required: true
        *      schema:
        *       type: integer
        */
        this.router.get('/verificar/:año/:mes/:dia', validator.fechavalidar, async (req,res)  => await  festivosController.verificar(req, res));
    };
    
    get getRouter(){
        return this.router;
    };

    }

module.exports = new CiudadRutas().getRouter;