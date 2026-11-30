/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author amand
 */
public class BancoCapitulos {
     private final int TIEMPO_LIMITE = 90;

    public Capitulo crearBosques() {

        Capitulo capitulo = new Capitulo("Bosques del Pacífico",
               "Reconocer animales y bosques protegidos de\nPuntarenas.",
                "En el Parque Nacional Corcovado, en la\n"
                + "península de Osa, el bosque tropical da\n"
                + "refugio al jaguar y a la lapa roja. La\n"
                + "lapa come semillas y frutos. El jaguar es\n"
                + "un felino que necesita grandes áreas de\n"
                + "bosque para encontrar alimento.\n"
                + "\n"
                + "El bosque nuboso de Monteverde recibe\n"
                + "humedad de las nubes y da refugio al\n"
                + "quetzal. En Manuel Antonio vive el mono\n"
                + "tití. Puedes ayudar a proteger a estos\n"
                + "animales al observarlos de lejos y dejar\n"
                + "que busquen su propio alimento.",
                "/imagenes/bosque.png");

        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Dónde vive el quetzal según la lectura?",
                "El bosque nuboso de Monteverde le da refugio.", 1, TIEMPO_LIMITE,
                new String[]{"En un arrecife", "En el bosque nuboso de Monteverde", "En una playa", "En mar abierto"}, 1));
        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Qué come la lapa roja?",
                "Las semillas y los frutos son parte de su alimentación.", 1, TIEMPO_LIMITE,
                new String[]{"Semillas y frutos", "Peces", "Arena", "Algas marinas"}, 0));
        capitulo.agregarActividad(new PreguntaVerdaderoFalso("Debemos darles comida a los animales silvestres.",
                "Deja que los animales busquen su alimento natural y\nobsérvalos de lejos.", 1, TIEMPO_LIMITE, false));
        capitulo.agregarActividad(new ActividadPareo("Une a cada animal con su refugio.",
                "El jaguar vive en Corcovado, el quetzal en Monteverde y\nel mono tití en Manuel Antonio.",
                3, TIEMPO_LIMITE, new String[]{"Jaguar", "Quetzal", "Mono tití"},
                new String[]{"Manuel Antonio", "Corcovado", "Monteverde"}, new int[]{1, 2, 0}));

        return capitulo;
    }

    public Capitulo crearManglares() {

        Capitulo capitulo = new Capitulo("Manglares",
               "Explicar cómo el manglar protege a los animales\ny la costa.",
                "En lugares como el golfo de Nicoya, el\n"
                + "agua dulce de algunos ríos se mezcla con\n"
                + "el agua salada del mar. Allí crecen\n"
                + "mangles, árboles que pueden vivir en\n"
                + "suelos fangosos y con sal.\n"
                + "\n"
                + "Las raíces del mangle frenan el agua y\n"
                + "ayudan a retener sedimentos. Entre ellas\n"
                + "se esconden peces jóvenes. En el lodo\n"
                + "viven cangrejos y, en las ramas, aves como\n"
                + "las garzas encuentran sitios para\n"
                + "descansar. Mantener el manglar limpio\n"
                + "protege a todos estos seres vivos.",
                "/imagenes/manglar.png");

        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Dónde se esconden los peces jóvenes?",
                "Las raíces del mangle ofrecen refugio a los peces pequeños.", 1, TIEMPO_LIMITE,
                new String[]{"En las ramas", "En lo alto del árbol", "Entre las raíces", "En un nido"}, 2));
        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Qué aguas pueden mezclarse en el manglar?",
                "El agua dulce del río se mezcla con el agua salada del mar.", 1, TIEMPO_LIMITE,
                new String[]{"Dulce y salada", "Solo agua dulce", "Solo agua de lluvia", "Solo agua salada"}, 0));
        capitulo.agregarActividad(new PreguntaVerdaderoFalso("Las raíces del mangle ayudan a retener sedimentos.",
                "Las raíces frenan el agua y atrapan materiales como el\nlodo.", 1, TIEMPO_LIMITE, true));
        capitulo.agregarActividad(new ActividadPareo("Une a cada animal con su lugar en el manglar.",
                "El pez se esconde entre raíces, el cangrejo camina en el\nlodo y la garza descansa en las ramas.",
                3, TIEMPO_LIMITE, new String[]{"Pez joven", "Cangrejo", "Garza"},
                new String[]{"Ramas", "Lodo", "Raíces"}, new int[]{2, 1, 0}));

        return capitulo;
    }

    public Capitulo crearCostas() {

        Capitulo capitulo = new Capitulo("Playas y mar",
               "Identificar especies costeras y maneras de\ncuidarlas.",
                "En las aguas del Parque Nacional Marino\n"
                + "Ballena, en Uvita, se pueden observar\n"
                + "ballenas jorobadas durante sus temporadas\n"
                + "de visita. Algunas llegan a tener a sus\n"
                + "crías.\n"
                + "\n"
                + "En otras playas del Pacífico, como\n"
                + "Ostional, las tortugas lora ponen huevos\n"
                + "en la arena. Las crías salen del nido y\n"
                + "caminan hacia el mar. Las luces fuertes\n"
                + "pueden desorientarlas. Si visitas una\n"
                + "playa, recoge tu basura y sigue las\n"
                + "indicaciones de las personas que cuidan el\n"
                + "lugar.",
                "/imagenes/playa.png");

        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Dónde pone sus huevos la tortuga lora?",
                "La tortuga cava su nido en la arena de la playa.", 1, TIEMPO_LIMITE,
                new String[]{"En la arena", "En un árbol", "En el mar abierto", "En el cauce del río"}, 0));
        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Qué ballena visita las aguas de Uvita?",
                "Las jorobadas visitan las aguas de Uvita en ciertas temporadas.", 1, TIEMPO_LIMITE,
                new String[]{"La ballena azul", "La ballena franca", "La ballena gris", "La ballena jorobada"}, 3));
        capitulo.agregarActividad(new PreguntaVerdaderoFalso("Las luces fuertes pueden desorientar\na las tortugas recién nacidas.",
                "Evita iluminar las crías para que puedan orientarse\nhacia el mar.", 1, TIEMPO_LIMITE, true));
        capitulo.agregarActividad(new ActividadPareo("Une cada elemento con lo que le corresponde.",
                "La tortuga anida en arena, la ballena nada frente a\nUvita y la basura debemos recogerla.",
                3, TIEMPO_LIMITE, new String[]{"Tortuga lora", "Ballena jorobada", "Basura"},
                new String[]{"Frente a Uvita", "Recogerla", "Nido en arena"}, new int[]{2, 0, 1}));

        return capitulo;
    }

    public Capitulo crearIslas() {

        Capitulo capitulo = new Capitulo("Isla del Coco",
               "Relacionar los seres vivos de una isla oceánica\ncon sus ambientes.",
                "La Isla del Coco es un parque nacional del\n"
                + "Pacífico costarricense. En sus aguas se\n"
                + "pueden ver tiburones martillo, que se\n"
                + "reconocen por su cabeza ancha. También hay\n"
                + "arrecifes donde los peces pequeños\n"
                + "encuentran escondites.\n"
                + "\n"
                + "En el bosque húmedo crecen helechos. Aves\n"
                + "marinas como las fragatas vuelan sobre el\n"
                + "agua. Proteger tanto la isla como el mar\n"
                + "que la rodea ayuda a conservar esta\n"
                + "variedad de seres vivos.",
                "/imagenes/isla.png");

        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Cómo reconoces al tiburón martillo?",
                "Tiene una cabeza ancha que se parece a un martillo.", 1, TIEMPO_LIMITE,
                new String[]{"Por sus patas", "Por su plumaje", "Por su cabeza ancha", "Por su caparazón"}, 2));
        capitulo.agregarActividad(new PreguntaSeleccionUnica("¿Qué plantas crecen en el bosque húmedo de la isla?",
                "Los helechos crecen en sitios húmedos del bosque.", 1, TIEMPO_LIMITE,
                new String[]{"Algas marinas", "Helechos", "Cactus de desierto", "Trigo"}, 1));
        capitulo.agregarActividad(new PreguntaVerdaderoFalso("Los arrecifes ofrecen refugio a peces pequeños.",
                "Entre las formas del arrecife hay espacios donde los\npeces pueden esconderse.", 1, TIEMPO_LIMITE, true));
        capitulo.agregarActividad(new ActividadPareo("Une cada ser vivo con lo que lo distingue.",
                "El martillo tiene cabeza ancha, el helecho crece en el\nbosque y la fragata vuela sobre el mar.",
                3, TIEMPO_LIMITE, new String[]{"Tiburón martillo", "Helecho", "Fragata"},
                new String[]{"Bosque húmedo", "Vuela sobre el mar", "Cabeza ancha"}, new int[]{2, 0, 1}));

        return capitulo;
    }
}
