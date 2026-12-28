internal static class Program
{
    private static void Main()
    {
        NuriApplication.Run<CounterComponent>("Nuri Sample", width: 480, height: 320);
    }
}

public sealed class CounterComponent : Component
{
    public override IElement Render()
    {
        var (count, setCount) = useState(0);

        return Div(
            Button($"Count: {count}", () => setCount(current => current + 1)),
            Button("Reset", () => setCount(_ => 0))
        );
    }
}
