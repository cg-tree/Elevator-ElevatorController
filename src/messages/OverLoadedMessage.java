package messages;

public record OverLoadedMessage(boolean isOverweight)implements BusMessage {

    public static class Body{
        public final static int OVERWEIGHT = 1;
        public final static int NOT_OVERWEIGHT = 0;
    }
    @Override
    public int topic() {
        return Topics.OVERWEIGHT;
    }

    @Override
    public int[] body() {
        if(isOverweight){
            return new int[]{Body.OVERWEIGHT};
        }
        return new int[]{Body.NOT_OVERWEIGHT};
    }

    @Override
    public OverLoadedMessage fromBody(int[] body) {
        if(body[0] == Body.OVERWEIGHT){
            return new OverLoadedMessage(true);
        }
        return new OverLoadedMessage(false);
    }
}
