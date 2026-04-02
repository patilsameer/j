import java.util.stream.*;
import java.time.Instant;
import java.time.Duration;

public class Paralle {

    public static void display(int i){
            i=i*i;
            System.out.println(i);
    }
    public static void main(String[] args){
        Instant i1= Instant.now();
        IntStream.of(1,2,3,4,5,6).forEach(Paralle::display);
        Instant i2= Instant.now();

        System.out.println(Duration.between(i1, i2));

        Instant i3=Instant.now();
        IntStream.of(1,2,3,4,5,6).parallel().forEach(Paralle::display);
        Instant i4=Instant.now();
        
        System.out.println(Duration.between(i3, i4));
    }
}