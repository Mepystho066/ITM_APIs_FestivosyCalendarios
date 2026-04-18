const db = require('./db')

class Festivos {
    
    constructor(){
        this.collectionName = "festivos";
    }

    get _collection(){
        const basededatos = db.getDB();
        return basededatos.collection(this.collectionName);
    }

    async listar() {
        try{
            return await this._collection.find().toArray(); 
        }
        catch(error){ 
            this._handleError('listar', error);
        }
    }

    _handleError(method, error) {
        console.error(`Error en Festivos.${method}:`, error.message);
        throw error; 
    }

    async save(festivo){
        const database = await db.getDB();
        return await database.collection(this.collectionName).insertOne(festivo);
    }


    async findAll(){
        const database = await db.getDB();
        return await database.collection(this.collectionName).find().toArray();
    }

}
module.exports = new Festivos();