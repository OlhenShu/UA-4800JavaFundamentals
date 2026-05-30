package module8_Kateryna.practical_tasks.task2;

public class Plant {
    private int size;
    private Color color;
    private Type type;

    public Plant(int size, Color color, Type type) {
        this.size = size;
        this.color = color;
        this.type = type;
    }

    public void validateSize() throws SizeException {
        if (size < 0) {
            throw new SizeException("The plant size cannot be less than 0");
        }
        if (size > 100) {
            throw new SizeException("The plant size cannot be more than 100");
        }
    }

    public void validateColor() throws ColorException {
        if (this.color == null) {
            throw new NullPointerException("Color cannot be null");
        }
        try {
            Color.valueOf(color.toString().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ColorException("Invalid color: " + color);
        }
    }

    public void validateType() throws TypeException {
        if (this.type == null) {
            throw new NullPointerException("Type cannot be null");
        }
        try {
            Type.valueOf(type.toString().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new TypeException("Invalid type: " + type);
        }
    }

    @Override
    public String toString() {
        return "Plant characteristics:\n" +
                "  type: " + type + "\n" +
                "  size: " + size + "\n" +
                "  color: " + color;
    }
}
