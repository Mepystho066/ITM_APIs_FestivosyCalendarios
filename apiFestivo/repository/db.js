const {MongoClient} = require('mongodb')
const configDB = require('../config/db.config')


class ConnectionDB {
    constructor(){
        this.url = configDB.url; 
        this.client = new MongoClient(this.url)
        this.db  =null;
        this.nameDB = configDB.DATABASE;

    }
    async connection(){
        try {
            if (this.db) return this.db; 
            this.db = await this.client.db(this.nameDB); 
            console.log(`Conexión exitosa a :${this.nameDB}`)
            return this.db;
        }   
        catch(error){
            console.error("Error de conexión a la base de datos",error.message)    
            throw error;
        }
    };
    getDB(){
        if(!this.db){
            throw new Error("Debe llamar a 'connection' antes de obtener la base de datos.");
        }
        return this.db;
    };
    async close(){
        await this.client.close();
        this.db=null; 
        console.log("Conexión cerrada")
    };
}

module.exports = new ConnectionDB();