package org.zabalburu.app;

import java.time.LocalDate;

import org.zabalburu.model.Mascota;

public class Main {
    public static void main(String[] args) {
        Mascota mascota1 = new Mascota("bi", "Pastor Alemán", "7381j", LocalDate.of(2016, 05, 03));

        System.out.println("Mascota 1");
        System.out.println("Todos los datos son correctos");

        Mascota mascota2 = new Mascota("doggy", "  ", "5336j", LocalDate.of(2024, 07, 15));

        System.out.println("Mascota 2");
        System.out.println("Especie DESCONOCIDA");

        Mascota mascota3 = new Mascota("Alpha", " Malinois ", "j  ", LocalDate.of(2018, 11, 01));

       

        Mascota mascota4 = new Mascota(" ", " Rotweiler ", "20839", LocalDate.of(2024, 07, 15));

        
        Mascota mascota5 = new Mascota("cinderella ", " Bull Terrier ", "i739", null);

       

        Mascota mascota6 = new Mascota ( "Spirit ", " Husky ", "84823", LocalDate.of(2027, 02, 20));
        
        
        
        Mascota mascota7 = new Mascota ( " ", " Husky ", " ", LocalDate.of(2022, 04, 20));
        
        

         Mascota mascota8 = new Mascota ( "Patroclo ", "  ", " 49028", LocalDate.of(2028, 04, 20));
        
        
    

        System.out.println("Mascota 3");
        System.out.println("El chip no puede ser ni nulo ni puede estar vacío");
    
       
        System.out.println("Mascota 4");
        System.out.println("El nombre no puede ser ni nulo ni puede estar vacío");

        
        System.out.println("Mascota 5");
        System.out.println("La fecha de nacimiento no puede estar vacía");

       
        System.out.println("Mascota 7");
        System.out.println("El chip no puede ser ni nulo ni puede estar vacío");
        System.out.println("El nombre no puede ser ni nulo ni puede estar vacío");
    
    
        System.out.println("La fecha de nacimiento no puede ser futura");
    
    
        System.out.println("Mascota 8");
        System.out.println("Especie DESCONOCIDA");
        System.out.println("La fecha de nacimiento no puede ser futura");
        
    }


}