const { json } = require('express');
const festivoRepository= require('../repository/festivos.repository')
const fechaValidator = require('../validators/festivos.validator')

class FestivoController {
   
    async listar(req, res) {
        try {
            const data = await festivoRepository.listar();
            res.status(200).json(data);
        } catch (error) {
            res.status(500).json({ mensaje: "Error al obtener festivos", error: error.message });
    }}

    async obtenerFestivos(req,res){
        try {
            const festivos = await this.listaFestivos(req.params.año);
            res.status(200).json(festivos);
        } catch (error) {
            res.status(500).json({mensaje:"Error al obtener festivos",error:error.message})
        }
    }

    domPascuaYRamos(año){
        let a = año % 19;
        let b = año % 4;
        let c = año % 7;
        let d = (19 * a + 24) % 30;
        let dias = (2 * b + 4 * c + 6 * d + 5) % 7
        let DRamos = new Date(año, 2, 15 + (dias + d))
        let DPascua = new Date(DRamos)
        DPascua.setDate(DRamos.getDate() + 7)
        return {
            "domingo de Ramos":DRamos.toISOString().split("T")[0],
            "domingo de Pascua":DPascua.toISOString().split("T")[0]
    }}
    
    
    async festivosLista(req, res){
        try {
            res.status(200).json(calendario);
            
        } catch (error) {
            res.status(400).json({"Error al obtener festivos": error.message});
        }}
  
    async verificar(req, res) {
        try {
            const { año, mes, dia } = req.params;
            const calendario = await this.listaFestivos(año);
            const fechaBuscar = `${año}-${String(mes).padStart(2, '0')}-${String(dia).padStart(2,'0')}`;
            const esFestivo = calendario.find(f => f.fecha === fechaBuscar);
        if (esFestivo) {
            res.status(200).json("Es festivo");
        }
        return res.status(200).json("No es festivo");
        } catch (error) {
        res.status(500).json({
            mensaje: "Error al verificar fecha",
            error: error.message
        });
    }
    }
    async listaFestivos(año) {
        const festivos = await festivoRepository.listar();
        let pascuayramos = this.domPascuaYRamos(año)
        let pascuas = pascuayramos['domingo de Pascua'];
        let calendario = [];
        festivos.forEach(element => {
            switch (element.indice){
                case 1:
                    element.festivos.forEach(fec => {
                    let fecha = new Date(año,fec.mes -1,fec.dia);    
                    calendario.push({
                        "festivo":fec.nombre,
                        "fecha":fecha.toISOString().split("T")[0]
                    })
                    });
                break;
                case 2:
                    element.festivos.forEach(fec => {
                    let fecha = new Date(año, fec.mes - 1, fec.dia);
                    let diaSemana = fecha.getDay();
                    let diasParaLunes = (8 - diaSemana) % 7 || 7;
                    fecha.setDate(fecha.getDate() + diasParaLunes);
                    calendario.push({
                        "festivo":fec.nombre,
                        "fecha":fecha.toISOString().split("T")[0]
                    })
                    });
                break;
                case 3:
                    element.festivos.forEach(fec => {
                    let fecha = new Date(pascuas);
                    fecha.setDate(fecha.getDate() + fec.dias_pascua);
                    calendario.push({
                        "festivo":fec.nombre,
                        "fecha":fecha.toISOString().split("T")[0]
                    })
                });
                break;
                case 4:
                    element.festivos.forEach(fec => {
                    let fecha = new Date(pascuas);
                    fecha.setDate(fecha.getDate() + fec.dias_pascua);
                    let diaSemana = fecha.getDay();
                    let diasParaLunes = (8 - diaSemana) % 7 || 7;
                    fecha.setDate(fecha.getDate() + diasParaLunes);
                    calendario.push({
                        "festivo":fec.nombre,
                        "fecha":fecha.toISOString().split("T")[0]
                    })
                    });
                break;
            }}),
            calendario.push({"festivo":'Domingo de Ramos',
                    "fecha":pascuayramos['domingo de Ramos']})
        calendario.sort((a, b) => a.fecha.localeCompare(b.fecha));
        return calendario;
        
    }

}

module.exports =  new FestivoController();