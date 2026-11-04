<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Aire%20acondicionado&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>aire acondicionado</b>, fue desarrollado en <b>java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de monitoreo de equipos de aire acondicionado desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, listar, buscar, eliminar y mostrar el monitoreo</b> de los equipos almacenados. Cada equipo guarda datos como la marca, el modelo, la ubicación, la capacidad en BTU, la temperatura configurada, las horas de uso diario, el consumo energético, la fecha del último mantenimiento y el estado, utilizando arreglos con una capacidad máxima de <b>10 equipos durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y calcular estadísticas sobre los registros. Este proyecto permite poner en práctica los conocimientos adquiridos en java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando clases, colecciones y otras tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar aire acondicionado

<p align="justify">La opción <b>1) registrar aire acondicionado</b> permite agregar un nuevo equipo al sistema. Antes de realizar el registro, el programa comprueba que haya espacio disponible mediante la condición <b>total &gt;= marcas.length</b>. Si el arreglo está lleno, muestra el mensaje <b>"No hay espacio para registrar mas equipos."</b> y regresa al menú. Si existe espacio, genera automáticamente el <b>id</b> del equipo (<b>total + 1</b>), lo muestra en pantalla y solicita la <b>marca, modelo, ubicación, capacidad en BTU, temperatura configurada, horas de uso diario, consumo energético, fecha del último mantenimiento y estado</b>. Los datos se almacenan en la posición <b>total</b> de sus respectivos arreglos. Después de leer los valores numéricos, el programa usa <b>entrada.nextLine()</b> para limpiar el salto de línea pendiente en el buffer. Finalmente, muestra el mensaje <b>"Aire acondicionado registrado correctamente."</b> y aumenta la variable <b>total</b> en uno.</p>

### ✏️ Editar aire acondicionado

<p align="justify">La opción <b>2) editar aire acondicionado</b> permite modificar la información de un equipo registrado. Primero, el programa comprueba si existen equipos almacenados mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"No existen equipos registrados."</b>. En caso contrario, presenta una lista con todos los datos de cada equipo y solicita el ID del que se desea editar. Después, comprueba que el ID esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 y idBuscar &lt;= total</b>. Si la selección es válida, calcula la posición (<b>idBuscar - 1</b>) y solicita nuevamente los nueve datos del equipo, sobrescribiendo los valores de los arreglos correspondientes. Finalmente, presenta el mensaje <b>"Aire acondicionado actualizado correctamente."</b>. Si el ID no corresponde a un equipo registrado, informa <b>"ID no encontrada."</b>.</p>

### 📋 Listar aires acondicionados

<p align="justify">La opción <b>3) listar aires acondicionados</b> permite visualizar todos los equipos registrados actualmente. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen equipos registrados."</b>. Si hay equipos disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la posición 0 hasta <b>total - 1</b>. Durante el recorrido, muestra en una sola línea el ID, la marca, el modelo, la ubicación, la capacidad, la temperatura, las horas de uso, el consumo, la fecha de mantenimiento y el estado de cada registro. Esta función facilita consultar los datos existentes sin necesidad de buscar cada equipo individualmente.</p>

### 🔎 Buscar aire acondicionado

<p align="justify">La opción <b>4) buscar aire acondicionado</b> permite localizar un equipo mediante su ID. Primero, el programa comprueba si existen equipos registrados. Si no los hay, muestra el mensaje <b>"No existen equipos registrados."</b>. En caso contrario, solicita el ID que se desea buscar y verifica que esté dentro del rango válido (<b>idBusqueda &gt;= 1 y idBusqueda &lt;= total</b>). Si el ID es válido, calcula la posición correspondiente (<b>idBusqueda - 1</b>) y muestra los datos completos del equipo encontrado. Si el ID está fuera del rango, presenta el mensaje <b>"ID no encontrada."</b>. La búsqueda accede directamente a la posición del arreglo, por lo que no necesita recorrerlo completo.</p>

### 🗑️ Eliminar aire acondicionado

<p align="justify">La opción <b>5) eliminar aire acondicionado</b> permite eliminar un equipo registrado mediante su ID. Antes de comenzar, el programa comprueba que existan equipos almacenados. Si no hay registros, muestra el mensaje <b>"No existen equipos registrados."</b>. Si hay datos disponibles, presenta la lista completa de equipos y solicita el ID del que se desea eliminar. Después, verifica que la selección esté dentro del rango válido. Si el equipo existe, utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 2</b>, copiando en cada repetición los datos de la posición siguiente sobre la actual en los nueve arreglos. De esta manera se mantienen los arreglos paralelos sincronizados y sin espacios vacíos. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Aire acondicionado eliminado correctamente."</b>. Si el ID no corresponde a un equipo registrado, informa <b>"ID no encontrada."</b>.</p>

### 📊 Mostrar monitoreo

<p align="justify">La opción <b>6) mostrar monitoreo</b> calcula y presenta un resumen estadístico de todos los equipos registrados. Primero, el programa comprueba si existen registros; si no los hay, muestra el mensaje <b>"No existen equipos registrados."</b>. En caso contrario, inicializa los acumuladores y recorre los arreglos con un ciclo <b>for</b>, sumando el <b>consumo energético total</b>, la <b>temperatura total</b> y las <b>horas de uso totales</b>. Durante el mismo recorrido, realiza dos comparaciones independientes: una para identificar el equipo de <b>mayor consumo</b> y otra para identificar el de <b>mayor capacidad en BTU</b>, guardando la posición de cada uno para poder mostrar su marca y modelo. Además, cuenta los equipos según su estado usando <b>equalsIgnoreCase</b>: <b>"Activo"</b>, <b>"En mantenimiento"</b> u otros estados. Al terminar el ciclo, calcula el promedio de temperatura y el promedio de horas de uso dividiendo cada total entre <b>total</b>, y presenta el resumen completo en pantalla.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> finaliza la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Aire Acondicionado."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do ... while</b>, cuya condición es <b>opcion != 7</b>. De esta forma, el programa se mantiene en funcionamiento mientras el usuario realiza operaciones y termina únicamente cuando selecciona la opción de salida. Al finalizar el ciclo, el programa cierra el objeto <b>Scanner</b> con <b>entrada.close()</b>.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para guardar la opción seleccionada en el menú, controlar la cantidad de equipos registrados, recorrer los arreglos, seleccionar los equipos que se desean editar, buscar o eliminar, y almacenar los valores calculados en el resumen de monitoreo. Cada variable cumple una función específica dentro de las operaciones de gestión de equipos.</p>

🔢 **opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **total:** Almacena la cantidad actual de equipos registrados.

🆔 **id:** Almacena el identificador automático asignado al registrar un equipo.

🔍 **idBuscar, idBusqueda, idEliminar:** Almacenan el ID introducido por el usuario para editar, buscar o eliminar un equipo.

📍 **posicion:** Almacena la posición real del equipo dentro de los arreglos (ID - 1).

🔄 **i:** Funciona como contador en los ciclos **for** para recorrer los arreglos y desplazar los datos.

⚡ **consumoTotal:** Acumula el consumo energético de todos los equipos.

🌡️ **temperaturaTotal:** Acumula las temperaturas configuradas para calcular el promedio.

🕒 **horasTotal:** Acumula las horas de uso diario para calcular el promedio.

🏆 **mayorConsumo, posicionMayorConsumo:** Guardan el consumo más alto y la posición del equipo que lo tiene.

📐 **mayorCapacidad, posicionMayorCapacidad:** Guardan la mayor capacidad en BTU y la posición del equipo que la tiene.

✅ **activos, mantenimiento, otrosEstados:** Contadores que clasifican los equipos según su estado.

📈 **promedioTemperatura, promedioHoras:** Almacenan los promedios de temperatura y de horas de uso.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan nueve arreglos paralelos relacionados con los datos de cada equipo. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar la información correspondiente a un mismo aire acondicionado. Por ejemplo, los datos de un equipo almacenado en la posición <b>0</b> se encuentran distribuidos entre <b>marcas[0], modelos[0], ubicaciones[0], capacidadesBTU[0], temperaturas[0], horasUso[0], consumos[0], fechasMantenimiento[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los equipos de manera ordenada.</p>

🏷️ **marcas[10]:** Almacena la marca de cada equipo.

📝 **modelos[10]:** Almacena el modelo de cada equipo.

📍 **ubicaciones[10]:** Almacena la ubicación del equipo.

📐 **capacidadesBTU[10]:** Almacena la capacidad en BTU (arreglo de tipo entero).

🌡️ **temperaturas[10]:** Almacena la temperatura configurada en grados Celsius.

🕒 **horasUso[10]:** Almacena las horas de uso diario.

⚡ **consumos[10]:** Almacena el consumo energético en kWh.

🛠️ **fechasMantenimiento[10]:** Almacena la fecha del último mantenimiento.

📌 **estados[10]:** Almacena el estado actual del equipo.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b>, <b>else if</b> y <b>else</b> para comprobar si existe espacio antes de registrar un equipo, verificar si existen registros antes de realizar determinadas operaciones, validar el ID seleccionado para editar, buscar o eliminar, comparar los consumos y las capacidades para encontrar los valores máximos, y clasificar los equipos según su estado. Estas condiciones permiten que el programa responda de manera diferente según el contenido de los arreglos y el resultado de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do ... while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los equipos, calcular las estadísticas del monitoreo y, durante la eliminación, desplazar los datos de los equipos posteriores una posición hacia atrás. Por otro lado, el ciclo <b>do ... while</b> mantiene activo el menú principal para que el usuario pueda ejecutar diferentes operaciones antes de salir del programa.</p>

### 🎯 Estructura switch

<p align="justify">El programa evalúa el valor almacenado en la variable <b>opcion</b> mediante la estructura <b>switch</b> y ejecuta el bloque de instrucciones correspondiente. Cada <b>case</b> representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar, mostrar monitoreo o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el valor introducido no coincide con ninguna de las opciones definidas.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la instrucción <b>new</b> para establecer la capacidad de los arreglos que almacenan la información de los equipos, por ejemplo <b>new String[10]</b>, <b>new double[10]</b> o <b>new int[10]</b>. Se definieron <b>10 posiciones</b> para cada arreglo, lo que permite administrar hasta 10 equipos durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la posición 0 y <b>total - 1</b>.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un equipo para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 2</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los nueve arreglos. Después, la variable <b>total</b> disminuye en uno, de modo que la última posición deja de considerarse parte de los registros activos y queda disponible para ser sobrescrita en un nuevo registro. De esta manera, los equipos posteriores ocupan las posiciones libres sin dejar espacios vacíos entre los registros activos.</p>

### 🧮 Acumuladores, contadores y comparaciones

<p align="justify">En la opción de monitoreo se utilizan operadores de asignación compuesta como <b>+=</b> y <b>++</b> para acumular el consumo, la temperatura y las horas de uso, y para contar los equipos según su estado. También se emplean comparaciones con <b>&gt;</b> para encontrar, dentro del mismo recorrido, el mayor consumo y la mayor capacidad en BTU, cada uno con su propia posición. El método <b>equalsIgnoreCase</b> compara los estados sin distinguir entre mayúsculas y minúsculas, y la división entre <b>total</b> permite obtener los promedios de temperatura y de horas de uso.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los equipos registrados. La operación <b>crear</b> corresponde a <b>registrar aire acondicionado</b>, donde se introducen los datos de un nuevo equipo; <b>leer</b> se realiza mediante las opciones <b>listar aires acondicionados, buscar aire acondicionado y mostrar monitoreo</b>; <b>actualizar</b> corresponde a <b>editar aire acondicionado</b>, donde se modifican los datos de un equipo registrado; y <b>eliminar</b> se realiza mediante la opción <b>eliminar aire acondicionado</b>. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./aire_acondicionado.png" alt="diagrama de flujo de aire acondicionado" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen equipos registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar monitoreo</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen equipos registrados, muestra el mensaje <b>"No existen equipos registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío. En el caso del monitoreo, además evita acceder a la posición 0 de los arreglos y dividir entre cero al calcular los promedios.</p>

### ⚠️ Sin espacio para registrar

<p align="justify">Esta validación se utiliza durante el registro de nuevos equipos para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total &gt;= marcas.length</b> antes de permitir agregar un nuevo registro. Si el arreglo está lleno, muestra el mensaje <b>"No hay espacio para registrar mas equipos."</b> y regresa al menú, impidiendo registrar más equipos mientras se mantenga la capacidad máxima.</p>

### ❌ ID no encontrada

<p align="justify">Esta validación se utiliza en las opciones de editar, buscar y eliminar. El programa comprueba que el ID introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si la selección está fuera de ese rango, muestra el mensaje <b>"ID no encontrada."</b>. Esta validación evita modificar, consultar o eliminar posiciones que no corresponden a equipos registrados.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú. Como la condición de salida del ciclo es <b>opcion != 7</b>, el menú se vuelve a mostrar y el usuario puede elegir una opción correcta.</p>

<h2 align="center">🔧 Aspectos a mejorar</h2>

<p align="justify">Aunque el programa cumple con todas las operaciones planteadas, se identificaron algunos puntos que pueden mejorarse en futuras versiones. Primero, el ID de cada equipo se calcula a partir de su posición (<b>posición + 1</b>), por lo que al eliminar un equipo los IDs de los siguientes se recorren una posición. Segundo, el programa no valida el tipo de dato ingresado, por lo que si el usuario escribe letras donde se espera un número, se produce una <b>InputMismatchException</b> y la ejecución se detiene. Tercero, tampoco valida los rangos de los valores, por lo que acepta datos poco realistas como más de 24 horas de uso diario, temperaturas irreales o valores negativos de capacidad y consumo. Cuarto, el consumo se ingresa en kWh sin indicar el período al que corresponde, lo que puede dificultar la interpretación del consumo total. Además, la fecha del último mantenimiento se guarda como texto y solo se muestra, por lo que el monitoreo no la aprovecha, y puede quedar en contradicción con el estado "En mantenimiento". Por último, la línea que imprime los datos de un equipo se repite en varias opciones y podría moverse a un método reutilizable, y el programa podría reorganizarse en una clase <b>AireAcondicionado</b> con colecciones como <b>ArrayList</b> para eliminar el límite fijo de 10 registros.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de monitoreo de equipos de aire acondicionado en <b>java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar, eliminar y analizar información en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20aire%20acondicionado&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>