package messages;

public record DoorStateMessage(boolean isOpen)implements BusMessage {

    public static class Body{
        public final static int OPENING = 1;
        public final static int CLOSING = 2;
        public final static int FULLY_OPEN = 3;
        public final static int FULLY_CLOSED = 4;
        public final static int STOPPED = 5;
    }
    @Override
    public int topic() {
        return Topics.DOOR_STATE;
    }

    @Override
    public int[] body() {
        if(isOpen){
            return new int[]{Body.FULLY_OPEN};
        }
        return new int[]{Body.FULLY_CLOSED};
    }

    @Override
    public DoorStateMessage fromBody(int[] body) {
        return new DoorStateMessage(body[0] != Body.FULLY_CLOSED);
    }
}
