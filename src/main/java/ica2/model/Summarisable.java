package ica2.model;

public interface Summarisable {

    String summary();

    default String summaryLine(int width)
    {
        if (width < 0)
        {
            throw new IllegalArgumentException("width must be >= 0, got: " + width);
        }
        return fitWidth(summary(), width);
    }

    default String label()
    {
        return "Summary: " + summary();
    }

    private String fitWidth(String text, int width)
    {
        String value = (text == null) ? "" : text;

        if (value.length() > width)
        {
            return value.substring(0, width);
        }

        if (value.length() < width)
        {
            return value + " ".repeat(width - value.length());
        }

        return value;
    }
}