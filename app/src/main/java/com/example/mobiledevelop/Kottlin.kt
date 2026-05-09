package com.example.mobiledevelop

import kotlin.random.Random

fun main() {
    println("variables");

    val name = "Andres";
    val age: Int = 40;
    val height = 1.68;
    val isLogin = Random.nextBoolean()

    //interpolacion de cadenas
    var message = "Soy $name, tengo $age y mido $height ${validateHeight(height)}";

    if (isLogin) {
        message += " estoy logeado"
    }

    // estructura de datos
    val productName = listOf<String>("Teclado", "Mouse");
    println(productName);

    val productPrice = mutableListOf<Int>(100,200);
    productPrice.add(900);
    println(productPrice);

    //maps
    val teclado = mapOf<String, Any>(
        "name" to "Teclado",
        "price" to 300
    );
    println(teclado);

    for(product in productPrice){
        println(product);
    }

    // nullabilidad
    val nameNull : String? = null;
    println(nameNull);

    println(message);


    val funLamd: (String, String) -> String = { name, lastname -> "hola $name $lastname"};

    println(funLamd("Andres", "Ariza"));


    val operarNum: (Int, Int, (Int, Int) -> Int) -> Int = {a: Int, b: Int, myLambda: (Int, Int)->Int -> myLambda(a,b) };
    val suma : (Int, Int) -> Int ={a: Int, b: Int -> a + b};
    val resta : (Int, Int) -> Int ={a: Int, b: Int -> a - b};


    println(operarNum(3, 4, suma));
    println(operarNum(65, 44, resta));

}

fun validateHeight(height: Double): String {
    var message = "";
    when{
        height < 1.5 -> {
            message += ", soy bajito"
        }
        height >= 1.5 && height < 2 -> {
            message += ", soy de estatura promedio"
        }
        else -> {
            message += ", soy alto"
        }
    }
    return message;
}