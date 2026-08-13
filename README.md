# 01_PSW_BriseydaArbizu

### Justificación del 8.º Caso de Prueba (Reto)

**Caso evaluado:** `testEstaAprobadoCaso8Reto` (Evaluación de promedio = `12.99`)

> Este caso prueba el valor límite de 12.99 para asegurar que el sistema no redondee la nota hacia arriba ni apruebe por error a un estudiante que no llegó al 13.0 requerido por la regla de negocio.

### Actividad Adicional: Método de Descuentos

**5.º Caso Propuesto:** `testCalcularPrecioFinalCaso5Reto` (Precio = 100, Descuento = 25% $\rightarrow$ Resultado esperado: `75.0`)

> **Justificación de selección:**
> Se decidió probar un descuento del 25% por representar una tasa de oferta comercial estándar de temporada (un cuarto del valor total). Evaluar este porcentaje asegura que el método procese correctamente valores intermedios habituales de promoción, garantizando un cálculo exacto que protege el margen de ganancia de la empresa sin distorsionar el precio final.