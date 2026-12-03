package fr.aelion.java.intro.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Sample {
    public static void main( String [] args ) {

        List<String> collection = new ArrayList<>();
        collection.add( "Java" );
        collection.add( "c" );
        collection.add( "Python" );
        collection.add( "C++" );
        collection.add( "ada" );
        collection.add( "lisp" );

        collection.sort( new Comparator<String>() {
            @Override public int compare( String l1, String l2 ) {
                return l1.compareToIgnoreCase( l2 );
            }
        } );

        collection.sort((s1, s2) -> s1.compareToIgnoreCase(s2));

        collection.sort(String::compareToIgnoreCase);

        for ( String language : collection ) {
            System.out.println( language );
        }

        collection.forEach(s -> System.out.println());

        collection.forEach(System.out::println);
    }

}
