package messages;

public record ServiceMessage(int floor) implements BusMessage {

    @Override
    public int topic(){
        return Topics.SERVICE;
    }

    @Override
    public int[] body() {
        return new int[]{floor()};
    }

    @Override
    public ServiceMessage fromBody(int[] body) {
        return new ServiceMessage(body[0]);
    }
}
