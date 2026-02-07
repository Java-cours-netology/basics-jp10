import java.time.LocalDateTime;

public class SmartLogger implements Logger{
    private final String[] patterns = {"ERROR", "INFO"};
    private int numMsg = 1;

    @Override
    public void log(String message){
        String typeMsg = patterns[1];

        if(message.toUpperCase().contains(patterns[0])){
            typeMsg = patterns[0];
        }

        System.out.printf("%s #%d: " + LocalDateTime.now() + " |-> <<%s>>\n",typeMsg, this.numMsg, message);
        ++this.numMsg;
    }
}
