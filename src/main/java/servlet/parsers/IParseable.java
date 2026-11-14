package servlet.parsers;

public interface IParseable<T> {

	public T parse() throws GenericParseExeption;
}
