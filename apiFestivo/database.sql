use festivos;

db.festivos.insertOne({
  indice: 1,
  tipo: "fijo",
  modo_calculo: "no se puede variar",
  festivos: [
    { dia: 1, mes: 1, nombre: "Año nuevo" },
    { dia: 1, mes: 5, nombre: "Día del Trabajo" },
    { dia: 20, mes: 7, nombre: "Independencia Colombia" },
    { dia: 7, mes: 8, nombre: "Batalla de Boyacá" },
    { dia: 8, mes: 12, nombre: "Inmaculada Concepción" },
    { dia: 25, mes: 12, nombre: "Navidad" }
  ]
})
db.festivos.insertOne({
  indice: 2,
  tipo: "puente festivo",
  modo_calculo: "se traslada al siguiente lunes",
  festivos: [
    { dia: 6, mes: 1, nombre: "Santos Reyes" },
    { dia: 19, mes: 3, nombre: "San José" },
    { dia: 29, mes: 6, nombre: "San Pedro y San Pablo" },
    { dia: 15, mes: 8, nombre: "Asunción de la Virgen" },
    { dia: 12, mes: 10, nombre: "Día de la Raza" },
    { dia: 1, mes: 11, nombre: "Todos los santos" },
    { dia: 11, mes: 11, nombre: "Independencia de Cartagena" }
  ]
})
db.festivos.insertOne({
  indice: 3,
  tipo: "basado en pascua",
  modo_calculo: "se calcula con la fecha de pascua",
  festivos: [
    { nombre: "Jueves Santo", dias_pascua: -3 },
    { nombre: "Viernes Santo", dias_pascua: -2 },
    { nombre: "Ascensión del Señor", dias_pascua: 43 },
    { nombre: "Corpus Christi", dias_pascua: 64 },
    { nombre: "Sagrado Corazón", dias_pascua: 71 }
  ]
})
db.festivos.insertOne({
  indice: 4,
  tipo: "basado en pascua y ley de 'Puente festivo'",
  modo_calculo: "se calcula opteniendo domindo de pascua y siguente lunes",
  festivos: [
    { nombre: "Jueves Santo", dias_pascua: -3 },
    { nombre: "Viernes Santo", dias_pascua: -2 },
    { nombre: "Ascensión del Señor", dias_pascua: 43 },
    { nombre: "Corpus Christi", dias_pascua: 64 },
    { nombre: "Sagrado Corazón", dias_pascua: 71 }
  ]
})