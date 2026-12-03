package messages;

import common.Direction;

public record CabinArrivalMessage(int floor, boolean stopped, Direction directionOfTravel) implements BusMessage {
    public static class Body{
        public final static int STOPPED = 0;
        public final static int IN_MOTION = 1;
        public final static int DOWN = 0;
        public final static int UP = 1;
    }
    @Override
    public int topic() {
        return Topics.ARRIVED;
    }

    @Override
    public int[] body() {
        return new int[]{
                floor,
                stopped ? Body.STOPPED : Body.IN_MOTION,
                directionOfTravel == Direction.UP ? Body.UP : Body.DOWN
        };
    }

    @Override
    public CabinArrivalMessage fromBody(int[] body) {
        return new CabinArrivalMessage(
                body[0],
                body[1] == Body.STOPPED,
                body[2] == Body.UP ? Direction.UP : Direction.DOWN);
    }
}
