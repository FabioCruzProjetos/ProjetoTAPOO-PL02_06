package pt.unips.tapoo.Model;

import com.brunomnsilva.smartgraph.graph.Edge;
import com.brunomnsilva.smartgraph.graph.Vertex;

public class PowerLine<E, V> implements Edge<E, V>
{
    private E element;
    private Vertex<V> vertexOutBound;
    private Vertex<V> vertexInBound;
    private double size;
    private Tension kvTension;
    private Double mwMaxCapacity;
    private boolean isActive;

    public PowerLine(E element, Vertex<V> vertexOutBound, Vertex<V> vertexInBound)
    {
        this.element = element;
        this.vertexOutBound = vertexOutBound;
        this.vertexInBound = vertexInBound;
        this.isActive = true;
    }

    @Override
    public E element()
    {
        return element;
    }

    public boolean contains(Vertex<V> vertex)
    {
        return vertexOutBound == vertex || vertexInBound == vertex;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Vertex<V>[] vertices()
    {
        return (Vertex<V>[]) new Vertex[] { vertexOutBound, vertexInBound };
    }

    public void toggleIsActive()
    {
        isActive = !isActive;
    }

    @Override
    public String toString()
    {
        return String.valueOf(element);
    }
}