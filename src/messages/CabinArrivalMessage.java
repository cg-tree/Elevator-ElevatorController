package messages;

import common.Direction;

public record CabinArrivalMessage(int floor, boolean stopped, Direction directionOfTravel) implements BusMessage {
    public static class Body{
        public final static int CABIN_STOPPED_Mask = 2;
        public final static int DIRECTION_UP_Mask = 1;
    }
    @Override
    public int topic() {
        return Topics.ARRIVED;
    }

    /**
     * Ignores the stopped and directionOfTravel fields for compatability.
     */
    @Override
    public int[] body() {
        return new int[]{floor()};
    }

    /**
     * Ignores the stopped and directionOfTravel fields for compatability.
     * WARNING: We don't know `stopped` or `directionOfTravel`!
     */
    @Override
    public CabinArrivalMessage fromBody(int[] body) {
        return new CabinArrivalMessage(body[0], false, Direction.UP);
    }

    public int[] bitPackedBody() {
        int s = 0;
        if (stopped) {
            s = Body.CABIN_STOPPED_Mask;
        }
        int d = 0;
        if(directionOfTravel == Direction.UP){
            d = Body.DIRECTION_UP_Mask;
        }
        return new int[]{( floor << 2 ) | ( s | d )};
    }

    public CabinArrivalMessage bitPackedFromBody(int[] body){
        int floor = body[0]>>2;
        boolean stopped = (body[0] & Body.CABIN_STOPPED_Mask) == Body.CABIN_STOPPED_Mask;
        Direction direction = Direction.DOWN;
        if((body[0] & Body.DIRECTION_UP_Mask) == Body.DIRECTION_UP_Mask){
            direction = Direction.UP;
        }

        return new CabinArrivalMessage(floor, stopped, direction);
    }

}
