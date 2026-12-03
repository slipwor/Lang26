public class FixedQueue implements ICharQ {
    private char[] q;
    private int putloc, getloc;
    public FixedQueue(int size) {
        q = new char[size];
        putloc = getloc = 0;
    }
    //Помещение символа в очередь
    public void put(char ch)
        throws QueueFullException {
        if(putloc==q.length)
            throw new QueueFullException(q.length);
        q[putloc++] = ch;
    }
    //Извлечение символа из очереди
    public char get()
        throws QueueEmptyException {
        if(getloc == putloc)
            throw new QueueEmptyException();
        return q[getloc++];
    }
}
