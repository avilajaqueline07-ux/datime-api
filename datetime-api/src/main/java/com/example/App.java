package com.example;

import java.awt.event.WindowStateListener;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.chrono.ChronoPeriod;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

public class App {
    public static void main(String[] args) {
      	/* Lo moderno para el manejo de fecha y hora surgio en la version 8 de Java,
    	 * porque anteriormente lo que existia era la clase Date que nada o poco tiene
    	 * que ver con las API actuales para el manejo de fecha y hora 
    	 * 
    	 * En la documentacion oficial de Java, aparece en el siguiente link:
    	 * https://docs.oracle.com/javase/tutorial/datetime/index.html 
    	 * 
    	 * Los objetos de esta API, es decir, para el manejo de fecha y hora son
    	 * INMUTABLES, y no se instancian o crean invocando a constructores sino
    	 * a metodos que implementan el patron factoria, es decir metodos estaticos, 
    	 * creacionales, para crear objetos
    	 * 
    	 * */
    	
    	LocalDate today = LocalDate.now();
    	System.out.println("La fecha actual es:"+ today);
    	
    	/* Una fecha se puede representar de muchas maneras, pero internamente se debe
    	* almacenar en la llamada forma canonica, que es año-mes-dia */
    	/*Tambien es posible construir uan fecha a partir de suministrar año, mes, dia */
    	
    	LocalDate fechaConcreta = LocalDate.of(2026, Month.JUNE, 25);
    	
    	/* Ejemplo # 1. Supongamos que en una empresa se paga dos dias antes que termine el mes 
    	* ¿Como podriamos saber en el mes de agosto la fecha de cobro, y el nombre del dia de la 
    	* semana, es Español, en el cual tiene lugar el pago de la nomina? */
    	
    	LocalDate fechaEnAgosto = LocalDate.of(2026, Month.AUGUST, 5);
    	
    	/* Recordar que un objeto de tipo LocalDate o LocalDateTime, una vez creado es inmutable,
    	* y lo mas parecido a un metodo setter que permita modificar una fecha es el metodo
    	* with() */

    	LocalDate fechaDeCobroEnAgosto = fechaEnAgosto
    			                        .with(TemporalAdjusters.lastDayOfMonth()).minusDays(2);
    	
    	System.out.println("La fecha de cobro en agostoes:"+fechaDeCobroEnAgosto);
    	
    	// el dia de la semana en el cual se paga es 
    	DayOfWeek dow = fechaDeCobroEnAgosto.getDayOfWeek();
    	
    	System.out.println("El dia de la semana en el cual se cobra es:"+ dow);
    	
    	// Mostrar el dia en Español 
    	
    	Locale locale = Locale.of("es"," ES");
    	
    	System.out.println("El dia de cobro en Español es:" +dow.getDisplayName(TextStyle.FULL, locale));
    	
    	/*El enum ChronoUnit*/
    	
    	// Para saber la edad de una persona, dada la fecha de nacimiento,es decir
    	//cuantos años tiene 
    	 
    	
    	LocalDate fechaNacimiento = LocalDate.of(1989, Month.JULY, 1);
    	
    	long edad = ChronoUnit.YEARS.between(fechaNacimiento, today);
    	
    	System.out.println("Usted tiene"+edad+"años");
    	
    	
    	Long diasVividos =ChronoUnit.DAYS.between(fechaNacimiento, today);
    	System.out.println("Ha vivido suponiendo que no duerme 8 horas al dia,por que"+
    	" habria vivido menos. jajajaj" + diasVividos);
    	
    	// Ejercicio # 1 del Viernes 26 de Junio, por cortesia de Juan Carlos.
    	// Extraer el nombre del dia de tu fecha de nacimiento en Español
    	

    	LocalDate fechaNacimiento1 = LocalDate.of(1989, Month.JULY, 1);
   
    	DayOfWeek dow2  = fechaNacimiento1 .getDayOfWeek(); 
    	System.out.println("El dia de la semana en que nacio:"+ dow2);
    	
    	Locale locale1 = Locale.of("es","ES");
        
    	System.out.println("El dia que nacio es:" + dow2.getDisplayName(TextStyle.FULL, locale1));
    	
    	
    	/* A continuacion vamos estudiar las clases Period y Duration, que 
    	* se utilizan conjuntamente con ChronoUnit. Period mide Años, meses, dias,
    	* mientras que Duration mide horas, minutos, segundo, milisegundos, nano, etc.
    	* */

    	// Ejemplo de uso de la clase Period, a continuacion:
    	
    	
    	/*Clase Period, Ejemplo de uso:
    	 * 
    	 * Clacular cuanto falta para tu proxima fecha de cumpleños, en dias,meses en dias
    	 * totales. La clase Periodo sera utilizada para determinar el valor en meses y dias .
    	 * El metodo between del enum ChronoUntit devolvera el valor en dias totales.*/
    	 
    	
    	LocalDate birthday = LocalDate.of(1960, Month.JANUARY, 1);
    	
    	LocalDate nextBDay = birthday.withYear(today.getYear());
    	/* Una vez mas vamos a demostrar que los objetos de tipo fecha y hora 
    	 * son imnutables , es decir, una vez creados no se pueden modificar*/
    	// valor actual de nextBDay
    	System.out.println("Proximo cumple: " + nextBDay);

    	// nextBDay = nextBDay.plusYears(1);

    	// proximo valor de nextBDay sera el mismo
    	System.out.println("Proximo valor de nextBDay: " + nextBDay);
    	
    	
    	// Si tu cumple ha tenido lugar ya este año, entoces le sumamos un año 
    	// a la fecha de tu cumple, porque ya no vas a cumplir hasta el año proximo
    	
    	if(nextBDay.isBefore(today)|| nextBDay.isEqual(today)) {
    	//Agregar un año a la fecha del proximo cumple
    		nextBDay = nextBDay.plusYears(1);
    		
    	}
    	
    	
    		Period p = Period.between(today, nextBDay);

    		long p2 = ChronoUnit.DAYS.between(today, nextBDay);

    		System.out.println("Faltan " + p.getMonths()
    		+ " meses y " + p.getDays() + " dias hasta que cumplas años nuevamente." +
    		"(" + p2 + " dias, en total" + ")");
    		
    		
    	 /*Manejo de horas, minutos y segundos, etc*/
    		
    	 LocalTime horaActual=LocalTime.now();
    	 
    	 System.out.println("La hora actual es:" + horaActual);
    	 
    	 // Para crear un objeto de tipo LocalTime
    	 
    	 LocalTime horaDeTerminar = LocalTime.of(21, 0);
    	 
    	 System.out.println("La clase termina a las " + horaDeTerminar +  "horas");
    	 
    	 /* Supongamos que tenemos un vuelo que sale a una hora y en una fecha determinada
    	 * y queremos saber cuantas horas demora en llegar a su destino */

    	 LocalDate fechaSalida = LocalDate.now();
    	 LocalTime horaSalida = LocalTime.of(23, 30);

    	 LocalDate fechaLlegada = fechaSalida.plusDays(1);
    	 LocalTime horaDeLlegada = LocalTime.of(10, 00);

    	 /* ¿Cuantas horas demora en llegar el vuelo a su destino? */
    	 
    	//Solucion de Carlos
     	LocalDateTime salida = LocalDateTime.of(fechaSalida, horaSalida);
     	LocalDateTime llegada = LocalDateTime.of(fechaLlegada, horaDeLlegada);	
     	
     	Duration duracion = Duration.between(salida, llegada);
     	
     	System.out.println("Duracion del vuelo " + duracion.toHours() + " horas "
     			+ "y " + (duracion.toMinutes() % 60) + " minutos.");

       // Solucion del Profesor, utilizando ChonoUnit, metodo Between()
     	//Considerando los datos originales 
     	
     	Long duracionEnhoras = ChronoUnit.HOURS.between(LocalDateTime.of(fechaSalida, horaSalida),
     			LocalDateTime.of(fechaLlegada, horaDeLlegada));
     	
     	System.out.println("El vuelo demora" + duracionEnhoras + "horas" );
     	
     	// A partir de la solucion de Carlos,mostrar las horas , los minutos 
     	//segundos extraidos
     	
    	System.out.println("El vuelo demora " +duracion.toHours()+"horas"+ "y"
    	+ duracion.toMinutes()% 60 +"minutos");
    }
    
}
