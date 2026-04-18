class FechasValidar {

    fechavalidar(req, res, next) {
        const { año, mes, dia } = req.params;

        const fecha = new Date(año, mes - 1, dia);

        const esValida =
            fecha.getFullYear() == año &&
            fecha.getMonth() == mes - 1 &&
            fecha.getDate() == dia;
        if (!esValida) {
            return res.status(400).json({
                error: "Fecha inválida"
            });
        }

        next();
    }

}

module.exports = new FechasValidar();