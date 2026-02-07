import java.time.LocalDateTime;

public class SimpleLogger implements Logger{

    @Override
    public void log(String message){
        System.out.printf(LocalDateTime.now() + ": <<%s>>\n", message);
    }
}
