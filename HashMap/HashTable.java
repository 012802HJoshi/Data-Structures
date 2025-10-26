import java.util.Arrays;
import java.util.LinkedList;

public class HashTable{
    private class Entry{
     private int key;
     private String value;
     public Entry(int key, String value){
     this.key = key;
     this.value = value;
     }
     }

    int capacity;
    private LinkedList<Entry>[] entries;

    public HashTable(int capacity){
    this.capacity = capacity;
    this.entries = new LinkedList[capacity];
    }

    private int hashFunction(int key){
        return key%capacity;
    }
    
    public void put(int key,String value){
    int index = hashFunction(key);
    if(entries[index]==null)
     entries[index]=new LinkedList<>();  

    var bucket = entries[index];
    for(var entry:bucket ){
        if(entry.key == key){
         entry.value = value;
         return;
        }
    }
    bucket.add(new Entry(key,value));
    }

    public String get(int key){
        int index = hashFunction(key);
        var bucket = entries[index];
        if(bucket !=null){
        for(var entry :bucket)
         if(entry.key == key){
           return entry.value;
        }
        }
        return null;
    }
    
    public void remove(int key){
        int index = hashFunction(key);
        var bucket = entries[index];
        if(bucket == null)
        throw new IllegalStateException();
        for(var entry :bucket){
            if(entry.key == key){
                bucket.remove(entry);
                return;
            }
        }

    }

    public String toString(){
        return Arrays.toString(entries);
    }

    public static void main(String[] args){
        HashTable hashTable = new HashTable(5);
        hashTable.put(6,"Harshit Joshi");
        hashTable.put(8,"Another Name");
        hashTable.put(11,"Collision ");
        System.out.println(hashTable.get(11));
        System.out.println(hashTable);
        hashTable.remove(11);
        System.out.println(hashTable);
    }
}