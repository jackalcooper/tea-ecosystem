public final class Counters {
    record Model(int left, int right) {}
    enum Msg { LEFT, RIGHT, QUIT }
    public static Component<Model, Msg, Never> component() {
        return new Component<>() {
            public Update<Model, Msg, Never> init(InitContext ctx) { return Update.next(new Model(0, 0)); }
            public Update<Model, Msg, Never> update(Model m, Msg msg) {
                return switch (msg) {
                    case LEFT -> Update.next(new Model(m.left() + 1, m.right()));
                    case RIGHT -> Update.next(new Model(m.left(), m.right() + 1));
                    case QUIT -> Update.next(m, Command.quit());
                };
            }
            public Element<Msg> view(Model m, ViewContext ctx) {
                return Elements.column(Elements.text("left: " + m.left()), Elements.text("right: " + m.right()));
            }
            public List<Binding<Msg>> bindings(Model m) {
                return List.of(new Binding<>(Key.parse("l"), Msg.LEFT), new Binding<>(Key.parse("r"), Msg.RIGHT), new Binding<>(Key.parse("q"), Msg.QUIT));
            }
        };
    }
    public static void main(String[] args) { Application.run(component()); }
}
