public class GetMessage {

    public String getAgent(String message){
        String[] messageSplit = message.split(":");
        return messageSplit[0];
    }

    public String getMessage(String message){
        String[] messageSplit = message.split(":");
        return messageSplit[1];
    }
}
