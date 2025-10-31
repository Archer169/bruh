package AcerC;

public record Token
(
	TokenType type,
	String value
)
{
	Token
	(
		TokenType type
	)
	{
		this(type, null);
	}

	public String Print()
	{
		if
		(
			value == null
		)
		{
			return "%s".formatted
				(
					type
				);
		}

		return "%s(%s)".formatted
			(
				type,
				value
			);
	}
}
