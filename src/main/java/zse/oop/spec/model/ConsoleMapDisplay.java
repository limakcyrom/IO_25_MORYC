package zse.oop.spec.model;

public class ConsoleMapDisplay implements MapChangeListener {
    private int updateCount = 0;

    @Override
    public synchronized void mapChanged(WorldMap worldMap, String message) {
        updateCount++;
        System.out.println("Mapa ID: " + worldMap.getId());
        System.out.println(message);
        System.out.println(worldMap.toString());
        System.out.println("Mapa zaktualizowana po raz: " + updateCount);
        System.out.println("==============================");
    }
}