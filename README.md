# Simulador de Autómatas

## Descripción del Proyecto
Este proyecto es una aplicación desarrollada en Java que permite la simulación de diversos autómatas y lenguajes formales estudiados en clase. La herramienta ofrece una interfaz basica manejada con javaFX para definir, configurar y probar el comportamiento de los diferentes tipos de automátas.

Los módulos incluidos son:
*   **Autómatas Finitos Deterministas (AFD)**
*   **Autómatas de Pila (AP)**
*   **Gramáticas Libres de Contexto (GLC)**
*   **Gramáticas Regulares**
*   **Máquinas de Turing**

---

## MANUAL DE USUARIO

Este manual describe el funcionamiento de los 5 módulos disponibles en el simulador.

### 1. AUTÓMATA FINITO DETERMINISTA (AFD)

**Descripción:**
Este módulo permite crear y simular un Autómata Finito Determinista. Un AFD es un modelo computacional que consiste en un conjunto de estados y transiciones entre ellos, activadas por símbolos de entrada.

**Entradas Requeridas:**
*   **Estados:** Lista de nombres de los estados separados por comas (ej: `q0,q1,q2`).
*   **Alfabeto:** Cadena de caracteres que representan los símbolos válidos (ej: `01`).
*   **Estado Inicial:** Nombre del estado donde inicia la simulación (ej: `q0`).
*   **Estados Finales:** Lista de estados de aceptación separados por comas (ej: `q2`).
*   **Transiciones:** Lista de reglas que definen el movimiento entre estados. Cada línea debe tener el formato: `Origen,Simbolo,Destino` (ej: `q0,0,q1`).

**Uso:**
1.  Ingrese los datos de configuración del autómata en los campos correspondientes.
2.  Haga clic en el botón **"Crear AFD"** para inicializar el autómata.
3.  Ingrese una cadena de prueba en el campo **"Cadena de Prueba"**.
4.  Haga clic en **"Probar Cadena"** para verificar si la cadena es aceptada o rechazada.

#### EJEMPLO DE USO
**Objetivo:** Crear un autómata que acepte cadenas binarias que terminen en '1'.
*   **Estados:** `q0,q1`
*   **Alfabeto:** `01`
*   **Estado Inicial:** `q0`
*   **Estados Finales:** `q1`
*   **Transiciones:**
    ```text
    q0,0,q0
    q0,1,q1
    q1,0,q0
    q1,1,q1
    ```
*   **Cadena de prueba:** "101" (Debe ser Aceptada)

---

### 2. AUTÓMATA DE PILA (AP)

**Descripción:**
Este módulo simula un Autómata de Pila, que extiende un autómata finito con una memoria auxiliar tipo pila (LIFO).

**Entradas Requeridas:**
*   **Estados:** Lista de estados separados por comas.
*   **Alfabeto de Entrada:** Caracteres válidos para la cadena de entrada.
*   **Alfabeto de Pila:** Caracteres válidos para almacenar en la pila.
*   **Estado Inicial:** Estado de inicio.
*   **Símbolo Inicial de Pila:** Carácter que se encuentra en la pila al inicio (ej: `Z`).
*   **Estados Finales:** Estados de aceptación.
*   **Transiciones:** Formato: `Origen,Entrada,Pop,Destino,Push` (ej: `q0,a,Z,q0,AZ`). Use 'lambda' o deje vacío para transiciones epsilon si el sistema lo soporta, o siga la notación específica de la interfaz.

**Uso:**
1.  Configure el autómata con los parámetros solicitados.
2.  Defina las transiciones cuidadosamente, especificando qué se lee, qué se saca de la pila y qué se mete.
3.  Inicie la simulación con una cadena de entrada para ver si es aceptada.

#### EJEMPLO DE USO
**Objetivo:** Aceptar cadenas de la forma a^n b^n (mismo número de 'a' seguidas de 'b').
*   **Estados:** `q0,q1,q2`
*   **Alfabeto Entrada:** `ab`
*   **Alfabeto Pila:** `aZ`
*   **Estado Inicial:** `q0`
*   **Símbolo Inicial Pila:** `Z`
*   **Estados Finales:** `q2`
*   **Transiciones** (Formato: `Origen,Entrada,Pop,Destino,Push`):
    ```text
    q0,a,Z,q0,aZ  (Lee 'a', saca Z, mete aZ)
    q0,a,a,q0,aa  (Lee 'a', saca 'a', mete aa)
    q0,b,a,q1,    (Lee 'b', saca 'a', no mete nada - cambio a estado q1)
    q1,b,a,q1,    (Lee 'b', saca 'a', no mete nada)
    q1,,Z,q2,Z    (Transición epsilon: Si pila tiene Z, va a q2 y acepta)
    ```

---

### 3. GRAMÁTICA LIBRE DE CONTEXTO (GLC)

**Descripción:**
Permite definir una Gramática Libre de Contexto y derivar cadenas o verificar si una cadena pertenece al lenguaje.

**Entradas Requeridas:**
*   **Símbolo Inicial:** El no-terminal por el que comienza la derivación (ej: `S`).
*   **Producciones:** Reglas de la forma `NoTerminal -> Producción`. Se ingresan especificando el lado izquierdo y el derecho.

**Uso:**
1.  Defina el símbolo inicial.
2.  Agregue las producciones una por una.
3.  Ingrese una cadena objetivo.
4.  El sistema intentará encontrar una derivación (secuencia de pasos) desde el símbolo inicial hasta la cadena objetivo.

#### EJEMPLO DE USO
**Objetivo:** Generar palíndromos de 'a' y 'b'.
*   **Símbolo Inicial:** `S`
*   **Producciones:**
    ```text
    S -> aSa
    S -> bSb
    S -> a
    S -> b
    S -> (vacio/epsilon)
    ```
*   **Cadena objetivo:** "aba" (El sistema mostrará la derivación `S -> aSa -> aba`)

---

### 4. GRAMÁTICA REGULAR

**Descripción:**
Módulo para trabajar con Gramáticas Regulares, que son equivalentes a los autómatas finitos.

**Entradas Requeridas:**
*   **Símbolo Inicial:** No-terminal de inicio.
*   **Producciones:** Reglas de producción. Generalmente de la forma `A -> aB` o `A -> a`.

**Uso:**
1.  Configure la gramática ingresando el símbolo inicial y las producciones.
2.  Ingrese una cadena para verificar si puede ser generada por la gramática.
3.  El sistema evaluará la cadena y determinará si pertenece al lenguaje definido.

#### EJEMPLO DE USO
**Objetivo:** Generar cadenas que inician con 'a' y terminan con 'b'.
*   **Símbolo Inicial:** `S`
*   **Producciones:**
    ```text
    S -> aB
    B -> b
    B -> aB
    B -> bB
    ```
*   **Cadena:** "aab" (Debe ser válida)

---

### 5. MÁQUINA DE TURING

**Descripción:**
Simulador de una Máquina de Turing estándar, el modelo computacional más potente.

**Entradas Requeridas:**
*   **Estados:** Conjunto de estados.
*   **Alfabeto de Cinta:** Símbolos permitidos en la cinta.
*   **Estado Inicial:** Estado de arranque.
*   **Estados de Aceptación:** Estados que detienen la máquina con éxito.
*   **Transiciones:** Formato: `Origen,Lectura,Destino,Escritura,Direccion (L/R)`. Ej: `q0,0,q1,1,R` (Estando en q0, lee 0, va a q1, escribe 1 y se mueve a la Derecha).

**Uso:**
1.  Defina la tabla de transiciones completa.
2.  Ingrese el contenido inicial de la cinta.
3.  Ejecute la simulación. El sistema mostrará paso a paso o el resultado final de la ejecución, indicando el estado de la cinta y la posición del cabezal.

#### EJEMPLO DE USO
**Objetivo:** Invertir bits (0->1, 1->0) en una cadena binaria y detenerse al final.
*   **Estados:** `q0,q1`
*   **Alfabeto Cinta:** `01_`
*   **Estado Inicial:** `q0`
*   **Estados Aceptación:** `q1`
*   **Transiciones:**
    ```text
    q0,0,q0,1,R  (Lee 0, escribe 1, mueve Derecha, sigue en q0)
    q0,1,q0,0,R  (Lee 1, escribe 0, mueve Derecha, sigue en q0)
    q0,_,q1,_,L  (Lee blanco, escribe blanco, mueve Izquierda, va a q1 y termina)
    ```
*   **Cinta inicial:** "101" -> Resultado final en cinta: "010"

---

### NOTAS GENERALES
*   Asegúrese de no dejar espacios innecesarios al ingresar listas separadas por comas.
*   Los símbolos suelen ser caracteres únicos.
*   Verifique que los estados utilizados en las transiciones hayan sido definidos previamente en la lista de estados.
