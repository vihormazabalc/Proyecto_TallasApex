# Proyecto TallasApex

•	Integrantes:  Matías Gaete – Vicente Hormazábal

•	Nombre del negocio y descripción en tres a cinco líneas: TallasApex es una app para empresas de confección textil que permite administrar y controlar el inventario de prendas de vestir (poleras, pantalones, entre otros). Permitiría registrar prendas indicando su precio, talla, tipo de tela y la cantidad disponible en stock. La app calcularía automáticamente el stock total del inventario entre todas las tallas de la prenda, y agrupara automáticamente las prendas por la institución a la cual pertenecen.

•	Elemento principal, sus datos comunes y sus tipos, con los datos propios de cada tipo y su rango o lista de opciones (C1): El elemento principal seria la super-clase Prenda, la cual contaría con el código identificador de la prenda (Generada automáticamente), el nombre de la prenda, la tallas (S, M, L, XL, 2XL), el precio unitario por talla (mayor a $0), el tipo de la tela (Algodón, Jersey, Franela, Pique, Casimir, Polar, Lycra, Dryfit), cantidad disponible en stock (número entero igual o mayor a 0), institución al cual la prende pertenece (Independiente, colegio, instituto, jardín, entre otros).
Polera: Tipo de manga (corta, larga, sin mangas), tipo de cuello (redondo, en V o polo).
Pantalón: Tipo de corte (recto, Slim o ancho), tipo cintura (normal o elasticada).
Polerón: Tipo de cierre (con cierre o sin cierre) y tipo de capucha (con capucha o sin capucha).

•	Valor calculado y regla de cálculo de cada tipo (C2):  El valor calculado corresponderá al valor total del inventario de cada prenda, tomando en cuenta su precio unitario y la cantidad disponible en stock.
Polera: Stock disponible entre todas las tallas de la prenda.
Pantalón: Stock disponible entre todas las tallas de la prenda, agregando un 10% adicional por concepto de confección al precio de cada talla (precio talla x 1.10).
Polerón: Stock disponible entre todas las tallas de la prenda, agregando un 5% adicional por concepto de confección al precio de cada talla (precio talla x 1.05).

•	Comportamiento común y tipos que lo comparten (C3):  Se implementará una interfaz llamada GestionableStock, que establecerá un comportamiento común para los diferentes tipos de prendas. La interfaz contará con:
aumentarStock(int cantidad): Permitirá incrementar la cantidad disponible de una prenda.
disminuirStock(int cantidad): Permitirá reducir la cantidad disponible de una prenda, siempre que exista stock suficiente.

•	Entidad relacionada y sus datos (C4):  La entidad relacionada será Cliente, que representará a los individuos, organizaciones o establecimientos que tienen prendas registradas en el inventario.
Sus atributos serán: Código identificador del Cliente. Nombre o razón social. Tipo de Cliente (Independiente, Colegio, Instituto, Jardín infantil, Empresa u Otro). Dirección. Teléfono de contacto.
Un cliente podrá tener asociadas múltiples prendas, mientras que cada prenda pertenecerá a un cliente determinado.

•	Identificador único: formato y dos ejemplos válidos (C5):  Cada prenda tendrá un código identificador único, generado automáticamente al momento de su registro.
El formato será: TA-XXXX
Donde: TA corresponde a TallasApex. XXXX corresponde a cuatro dígitos numéricos consecutivos.
Ejemplos válidos: TA-0001 - TA-0025
El código no podrá repetirse y tampoco podrá modificarse una vez que la prenda haya sido registrada.

•	Valores del estado, en orden (C6):  Cada prenda tendrá un estado que permitirá identificar su situación dentro del inventario.
Los estados serán: Registrada - Activa - Descontinuada.
Toda nueva prenda se registrará automáticamente con el estado Registrada.
Además, se implementará el estado del stock disponible independiente del estado actual (Registrada o Descontinuada), con los estados: Disponible (Stock mayor a 0) – Agotada (Stock igual a 0)

•	Para las variantes: límite de elementos por entidad relacionada (R2) y capacidad máxima de cada tipo (R3): 
Con la excepción de clientes independientes, cada institución, colegio, u otros podrán tener asociadas como máximo 20 prendas registradas. Si se intenta superar este límite, la aplicación rechazará el registro e indicará que la institución alcanzó su capacidad máxima.
Capacidad máxima por tipo de prenda; La aplicación permitirá registrar como máximo: 100 poleras. 100 pantalones. 80 polerones.
Estos límites considerarán solamente las prendas que no se encuentren en el estado de Descontinuada.



[DSY1102_EFT_Caso_de_negocio_TallasApex.docx](https://github.com/user-attachments/files/36182847/DSY1102_EFT_Caso_de_negocio_TallasApex.docx)
