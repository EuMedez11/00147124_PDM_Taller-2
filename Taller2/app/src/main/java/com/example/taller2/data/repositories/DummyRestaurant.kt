package com.example.taller2.data.repositories

import com.example.taller2.model.Dish
import com.example.taller2.model.Restaurant

val dummyRestaurants = listOf(
    Restaurant(
        id = 1,
        name = "Pizza Hut",
        description = "Es una cadena internacional de pizzerías fundada en 1958, reconocida como una de las más grandes del mundo con miles de restaurantes",
        imageUrl = "https://i.pinimg.com/1200x/32/47/db/3247db84de6bbe3f203c9ee046b370cc.jpg",
        rating = 4.9,
        categories = listOf("Pizzas","Italiana","Comida Rápida"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Pizza de peperoni",
                description = "Pizza clásica con pepperoni y abundante queso mozzarella derretido.",
                imageUrl = "https://images.unsplash.com/photo-1590133728822-cc311f9c280f?q=80&w=435&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
            ),
            Dish(
            id = 2,
            name = "Pizza Suprema",
            description = "Pizza con pepperoni, jamón, vegetales frescos y mezcla de quesos.",
            imageUrl = "https://images.unsplash.com/photo-1707528904229-d7e583579d1a?q=80&w=1032&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
            ),
            Dish(
                id = 3,
                name = "Breadsticks",
                description = " Palitos de pan horneados con mantequilla de ajo y queso parmesano.",
                imageUrl = "https://media.istockphoto.com/id/494180187/photo/italian-food.jpg?s=1024x1024&w=is&k=20&c=tAIi1MbG3XdOR8g4hyjZQZ5xAzO_aNjn1TF-8twvCpg="
            )
        )

    ),
    Restaurant(
    id = 2,
    name = "KFC",
    description = "Es una cadena multinacional estadounidense de restaurantes de comida rápida especializada en pollo frito",
    imageUrl = "https://i.pinimg.com/1200x/c9/b4/f1/c9b4f16ba40c5c65943477f5cbaae45e.jpg",
    rating = 3.5,
    categories = listOf("Comida Rápida","Americana"),
    menu = listOf(
        Dish(
            id = 1,
            name = "Pollo Frito",
            description = "Pollo frito crujiente por fuera y jugoso por dentro, preparado con la receta secreta de especias.",
            imageUrl = "https://i.pinimg.com/736x/71/04/68/7104688ada1a661b621e9403e1c2b2e4.jpg"
        ),
        Dish(
            id = 2,
            name = "Combo box",
            description = "Combo con piezas de pollo frito, papas crujientes y bebida refrescante.",
            imageUrl = "https://i.pinimg.com/736x/c9/6f/15/c96f15dfb2114031fb841496c14c1d48.jpg"
        ),
        Dish(
            id = 3,
            name = "Pure de papa bufalo",
            description = " Pure de papa con salsa bufalo y chunks",
            imageUrl = "https://i.pinimg.com/1200x/ec/47/0c/ec470c07759cb6fe8ebb2cd5ac0c39e4.jpg"
        )
    )

),
    Restaurant(
    id = 3,
    name = "China Work",
    description = "es una cadena de restaurantes de comida rápida rápida estilo chifa (fusión china-peruana) con presencia en El Salvador.",
    imageUrl = "https://play-lh.googleusercontent.com/y0NxcG4KMcCcs642e_SuY23sEoJlJ4tLVsHIIrMV0s5QTzeuALQSmvTcpa8cerGSjw",
    rating = 5.0,
    categories = listOf("Asiática","China"),
    menu = listOf(
        Dish(
            id = 1,
            name = "Boa",
            description = "Tipo de panecillo relleno, fermentado con levadura y cocinado al vapor.",
            imageUrl = "https://i.pinimg.com/1200x/ba/12/fb/ba12fb6d127455aea82b5e8b7c954e08.jpg"
        ),
        Dish(
            id = 2,
            name = "Chaomin",
            description = "Es un plato clásico de la cocina china que consiste en fideos salteados al wok con verduras y proteínas.",
            imageUrl = "https://i.pinimg.com/1200x/fc/26/c7/fc26c71dcaa96abb0ec2b599f62fcf70.jpg"
        ),
        Dish(
            id = 3,
            name = "Arroz cantones",
            description = " Arroz salteado con vegetales, huevo, jamón y pollo sazonado al estilo cantonés.",
            imageUrl = "https://i.pinimg.com/1200x/91/9f/11/919f111408e0a8ff7a2ab67f9e90782e.jpg"
        )
    )

),
    Restaurant(
        id = 3,
        name = "Taco bell",
        description = "Restaurante de comida rápida mexicana reconocido por sus tacos, burritos y sabores intensos.",
        imageUrl = "https://i.pinimg.com/736x/9b/d6/68/9bd6684d3538acc722652c81c4302cd4.jpg",
        rating = 1.2,
        categories = listOf("Mexicana","Comida Rápida","Americana"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Crunchy Taco",
                description = "Taco crujiente relleno de carne sazonada, lechuga fresca y queso cheddar.",
                imageUrl = "https://i.pinimg.com/1200x/23/10/50/231050876945793493d104b4b333c1dc.jpg"
            ),
            Dish(
                id = 2,
                name = "Burrito Supreme",
                description = "Burrito relleno de carne, frijoles, queso, crema y vegetales frescos.",
                imageUrl = "https://i.pinimg.com/736x/6d/00/38/6d003881c52d6fcccda3225637137396.jpg"
            ),
            Dish(
                id = 3,
                name = "Nachos BellGrande",
                description = "Nachos con carne sazonada, queso derretido, frijoles y crema.",
                imageUrl = "https://i.pinimg.com/736x/1f/28/62/1f2862e0b7a3a63df6665f4c016ae96f.jpg"
            )
        )

    ),
    Restaurant(
        id = 4,
        name = "Starbucks",
        description = "Cafetería reconocida por sus bebidas calientes, frías y postres.",
        imageUrl = "https://i.pinimg.com/1200x/59/83/14/598314074a9a7f3fcd0facf8f27d744d.jpg",
        rating = 3.2,
        categories = listOf("Bebidas", "Postres"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Frappuccino",
                description = "Bebida fría mezclada con café, hielo y crema batida.",
                imageUrl = "https://i.pinimg.com/1200x/62/89/fb/6289fbf5915a33c5eeddb3d89be5fc90.jpg"
            ),
            Dish(
                id = 2,
                name = "Latte",
                description = "Café espresso con leche caliente y espuma suave.",
                imageUrl = "https://i.pinimg.com/736x/35/49/6b/35496bb8025c8c8080bbcd858c30d210.jpg"
            ),
            Dish(
                id = 3,
                name = "Cheesecake",
                description = "Postre cremoso de queso con base de galleta dulce.",
                imageUrl = "https://i.pinimg.com/736x/48/ea/44/48ea44a352fd7e193b1f6572d0e24479.jpg"
            )
        )
    ),
    Restaurant(
        id = 5,
        name = "Burger King",
        description = "Cadena de hamburguesas a la parrilla con papas y bebidas.",
        imageUrl = "https://i.pinimg.com/736x/81/06/10/8106101624bd276213a4ddbec16ab8ef.jpg",
        rating = 4.9,
        categories = listOf("Hamburguesas", "Americana", "Comida Rápida"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Whopper",
                description = "Hamburguesa a la parrilla con vegetales frescos y carne jugosa.",
                imageUrl = "https://i.pinimg.com/736x/c9/43/35/c943355c6d65eff3afd788151db2ffd0.jpg"
            ),
            Dish(
                id = 2,
                name = "Papas Fritas",
                description = "Papas crujientes doradas acompañadas de salsa.",
                imageUrl = "https://i.pinimg.com/736x/2a/12/1f/2a121f43c4d31674303ca05a13230da4.jpg"
            ),
            Dish(
                id = 3,
                name = "Chicken Nuggets",
                description = "Trozos de pollo empanizados y crujientes.",
                imageUrl = "https://i.pinimg.com/1200x/b3/2f/47/b32f4772c2bfac33a6f5315f21c3f729.jpg"
            )
        )
    ),
    Restaurant(
        id = 6,
        name = "Subway",
        description = "Restaurante de sándwiches personalizados y opciones saludables.",
        imageUrl = "https://i.pinimg.com/736x/07/1c/e0/071ce0a40b2fe5753b882baef0bc1fa5.jpg",
        rating = 2.2,
        categories = listOf("Saludable", "Comida Rápida"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Sub Italiano",
                description = "Sándwich con jamón, pepperoni, queso y vegetales frescos.",
                imageUrl = "https://i.pinimg.com/736x/a3/16/c5/a316c54879d548341c1d244996ff6d1a.jpg"
            ),
            Dish(
                id = 2,
                name = "Sub de Pollo",
                description = "Pan recién horneado con pollo, queso y vegetales.",
                imageUrl = "https://i.pinimg.com/736x/12/4b/f6/124bf6ef69cfeab178f27f9657a3741f.jpg"
            ),
            Dish(
                id = 3,
                name = "Galleta Choco Chip",
                description = "Galleta dulce con chispas de chocolate recién horneada.",
                imageUrl = "https://i.pinimg.com/1200x/4a/87/a3/4a87a3dd3bb42366735d8e4f8a71adef.jpg"
            )
        )
    ),
    Restaurant(
        id = 7,
        name = "Panda Express",
        description = "Cadena de comida china-americana con sabores intensos y rápidos.",
        imageUrl = "https://i.pinimg.com/1200x/d3/a7/04/d3a704fc1212bc025460a6d10d878fc8.jpg",
        rating = 3.0,
        categories = listOf("Asiática", "China"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Orange Chicken",
                description = "Pollo crujiente cubierto con salsa dulce de naranja.",
                imageUrl = "https://i.pinimg.com/236x/84/69/20/846920efb9746755ef20754339982229.jpg"
            ),
            Dish(
                id = 2,
                name = "Fried Rice",
                description = "Arroz frito con vegetales y huevo sazonado.",
                imageUrl = "https://i.pinimg.com/1200x/e5/bb/ba/e5bbba3b6ff39f3fb6e9ae31a0a49639.jpg"
            ),
            Dish(
                id = 3,
                name = "Spring Rolls",
                description = "Rollitos crujientes rellenos de vegetales.",
                imageUrl = "https://i.pinimg.com/1200x/c0/6f/b4/c06fb40b2c2cce8cc0a4145aa1eeb105.jpg"
            )
        )
    ),
    Restaurant(
        id = 8,
        name = "Sushi Itto",
        description = "Restaurante japonés reconocido por sus rolls frescos y platillos asiáticos.",
        imageUrl = "https://i.pinimg.com/1200x/91/a3/4d/91a34d324e827c947973380900fdac2f.jpg",
        rating = 3.7,
        categories = listOf("Asiática", "Japonesa"),
        menu = listOf(
            Dish(
                id = 1,
                name = "California Roll",
                description = "Roll relleno de cangrejo, aguacate y pepino fresco.",
                imageUrl = "https://i.pinimg.com/736x/63/3e/18/633e18ae079c4f2de25d5754b1100cad.jpg"
            ),
            Dish(
                id = 2,
                name = "Tempura Roll",
                description = "Roll crujiente preparado con camarón tempura y salsa especial.",
                imageUrl = "https://i.pinimg.com/736x/ed/96/4a/ed964a569758de24368b2ca2d6eefe4f.jpg"
            ),
            Dish(
                id = 3,
                name = "Ramen",
                description = "Sopa japonesa con fideos, carne y vegetales calientes.",
                imageUrl = "https://i.pinimg.com/1200x/97/67/8a/97678a9a2e66f240ddbb0d9738e70174.jpg"
            )
        )
    ),
    Restaurant(
        id = 9,
        name = "Domino's Pizza",
        description = "Restaurante especializado en pizzas rápidas con gran variedad de ingredientes.",
        imageUrl = "https://i.pinimg.com/736x/24/77/1d/24771d8d836bf5a117d90cdbef6ca46b.jpg",
        rating = 5.0,
        categories = listOf("Pizzas", "Italiana", "Comida Rápida"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Pizza BBQ",
                description = "Pizza con salsa BBQ, pollo, cebolla y queso mozzarella.",
                imageUrl = "https://i.pinimg.com/1200x/69/88/f1/6988f103a71074f6086c86a969de3d40.jpg"
            ),
            Dish(
                id = 2,
                name = "Pizza Hawaiana",
                description = "Pizza clásica con jamón, piña y queso derretido.",
                imageUrl = "https://i.pinimg.com/1200x/9d/b7/50/9db750a4eafcf1d1fb551520018c8bf6.jpg"
            ),
            Dish(
                id = 3,
                name = "Chicken Wings",
                description = "Alitas de pollo bañadas en salsa picante y especias.",
                imageUrl = "https://i.pinimg.com/1200x/87/94/39/879439f292e6ce07921b16fb63cee240.jpg"
            )
        )
    ),
    Restaurant(
        id = 10,
        name = "McDonald's",
        description = "Cadena de comida rápida famosa por sus hamburguesas, papas fritas y postres.",
        imageUrl = "https://i.pinimg.com/736x/15/ee/25/15ee25561451d9b8ed1edf807dae9a46.jpg",
        rating = 2.8,
        categories = listOf("Hamburguesas", "Comida Rápida", "Americana"),
        menu = listOf(
            Dish(
                id = 1,
                name = "Big Mac",
                description = "Hamburguesa con doble carne, queso, lechuga y salsa especial.",
                imageUrl = "https://i.pinimg.com/736x/04/8c/6b/048c6b1988d5f8bcc2a5b2143f801b18.jpg"
            ),
            Dish(
                id = 2,
                name = "McNuggets",
                description = "Trozos de pollo empanizados acompañados de salsa.",
                imageUrl = "https://i.pinimg.com/736x/8c/89/6c/8c896c1ac2c866626bf9578b65c82b3c.jpg"
            ),
            Dish(
                id = 3,
                name = "McFlurry Oreo",
                description = "Helado cremoso mezclado con trozos de galleta Oreo.",
                imageUrl = "https://i.pinimg.com/736x/0a/76/7c/0a767cb9707fd3b7e852f1b6f80671dc.jpg"
            )
        )
    )
)