package expressions.binary;

import expressions.Expression;
import expressions.terminal.TerminalExpression;
import expressions.terminal.VariableExpression;

/**
 * Assignment expression.
 * Special cas of binary expression used to assign an {@link Expression}
 * to a {@link VariableExpression}
 * @param <E> The type of numbers in expressions
 */
public class AssignmentExpression<E extends Number> extends BinaryExpression<E>
{

	/**
	 * Valued constructor
	 * @param left the {@link VariableExpression} to assign with this operator
	 * @param right an {@link Expression} to be assigned
	 * @implSpec if right side expression can be evaluated its result shall be
	 * assigned to the left variable expression
	 */
	public AssignmentExpression(VariableExpression<E> left, Expression<E> right)
	{
		super(left, right, BinaryOperatorRules.ASSIGNMENT);
		// DONE Complete ...
		// Si c'est possible, on affecte la valeur
		if (right != null && right.hasValue()) {
			left.setValue(right.value());
		}
	}

	/**
	 * Default constructor.
	 * Builds an empty non evaluable assigment expression
	 */
	public AssignmentExpression()
	{
		this(null, null);
	}

	/**
	 * Numeric value of this expression.
	 * This implementation uses the {@link BinaryExpression#value()} but also
	 * ensures that if right side has a value it is copied to the left side.
	 * @return the numeric value of this expression as computed by
	 * {@link #operate(Number, Number)}
	 * @throws IllegalStateException if a value can't be evaluated right now
	 */
	@Override
	public E value() throws IllegalStateException
	{
		if (!hasValue())
		{
			throw new IllegalStateException("Assignment don't have a value yet");
		}
		// DONE Replace with correct implementation
		E result = right.value();
		((VariableExpression<E>) left).setValue(result);
		return result;
	}

	/**
	 * Indicate if this assignment has a value.
	 * An assignement has a value when both sides are non null and the right
	 * side can produce a value (which shall be copied to the left side during
	 * evaluation).
	 * @return true if expression can produce a value
	 * and calling {@link #value()} is legal. False otherwise
	 */
	@Override
	public boolean hasValue()
	{
		// DONE Replace with correct implementation
		// Si l'expression de gauche est null, l'assignation est invalide
		if (left == null) {
			return false;
		}

		// L'expression de gauche doit obligatoirement être une VariableExpression
		if (!(left instanceof VariableExpression)) {
			return false;
		}

		// Si l'expression de droite est null, on ne peut rien évaluer
		if (right == null) {
			return false;
		}

		// Si l'expression de droite n'a pas de valeur, l'assignation ne peut pas produire de valeur
		if (!right.hasValue()) {
			return false;
		}
		// Si l'expression de droite a une valeur, on peut l'évaluer
		return true;
	}

	/**
	 * Operate the concrete operation performed by this expression on operands,
	 * assignment operation always evaluate to the assigned variable value (value1)
	 * @param value1 first operand
	 * @param value2 second operand
	 * @return the value of the first operand
	 */
	@Override
	protected E operate(E value1, E value2)
	{
		// DONE Replace with correct implementation
		return value2;
	}

	/**
	 * Set new parent to expression.
	 * @param parent The parent to set
	 * @throws IllegalArgumentException if provided parent is a
	 * {@link BinaryExpression} since {@link AssignmentExpression} can't have a
	 * parent arithmetic expression
	 * @throws IllegalArgumentException if provided parent is a
	 * {@link TerminalExpression} since {@link AssignmentExpression} can't have
	 * a parent arithmetic expression
	 * @throws IllegalArgumentException if provided parent is a
	 * {@link BinaryExpression} since {@link AssignmentExpression} can't have
	 * a parent arithmetic expression
	 */
	@Override
	public void setParent(Expression<E> parent) throws IllegalArgumentException
	{
		// DONE Replace with correct implementation
		// Si c'est un binaire → interdit
		if (parent instanceof BinaryExpression) {
			throw new IllegalArgumentException("AssignmentExpression can't have a binary parent");
		}

		// Si c'est un terminal → interdit
		if (parent instanceof TerminalExpression) {
			throw new IllegalArgumentException("AssignmentExpression can't have a terminal parent");
		}

		// Si c'est un cycle → interdit
		if (contains(parent)) {
			throw new IllegalArgumentException("AssignmentExpression can't contain its parent");
		}

		this.parent = parent;
	}

	/**
	 * Left side expression setter.
	 * Special case for {@link AssignmentExpression} since the left side must be
	 * a {@link VariableExpression}.
	 * @param left the left expression to set
	 * @throws IllegalArgumentException if the provided left is not a
	 * {@link VariableExpression}
	 */
	@Override
	public void setLeft(Expression<E> left) throws IllegalArgumentException
	{
		// DONE replace with correct implementation
		if (left != null && !(left instanceof VariableExpression)) {
			throw new IllegalArgumentException("Left side must be a VariableExpression");
		}

		super.setLeft(left);

		// Si right a une valeur, on l’assigne
		if (left != null && right != null && right.hasValue()) {
			((VariableExpression<E>) left).setValue(right.value());
		}
	}

	/**
	 * Right side expression setter.
	 * Special case for {@link AssignmentExpression}
	 * @param right the right expression to set
	 */
	@Override
	public void setRight(Expression<E> right)
	{
		// DONE replace with correct implementation
		if (left != null && !(left instanceof VariableExpression)) {
			throw new IllegalArgumentException("Left side must be a VariableExpression");
		}

		super.setRight(right);

		// Si possible, on assigne la valeur
		if (left != null && right != null && right.hasValue()) {

			// On récupère la valeur de droite et on la copie dans la variable à gauche
			VariableExpression<E> var = (VariableExpression<E>) left;
			E value = right.value();
			var.setValue(value);
		}
	}
}
