package pl.gatomek.flightradar.eventsaver.application.port.out;

public interface IcaoNotificationPort {
    void notify(String icao);
}
