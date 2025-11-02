package example.domain.car;

public abstract class Car {
    private int id;
    private CarType type;

    public Car(CarType type, int id) {
        this.id = id;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public CarType getType() {
        return type;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (!(obj instanceof Car otherCar))
            return false;

        return ((otherCar.getId() == this.getId()) && (otherCar.getType() == this.getType()));
    }
}
