/**
 * Exercise 38: Decompile a Class File
 * Objective: Reverse engineer compiled Java bytecode.
 * 
 * This class is designed to be decompiled.
 * 
 * Tools that can decompile .class files:
 * 1. CFR: https://www.benf.org/other/cfr/
 * 2. JD-GUI: http://jd.benf.org/
 * 3. Procyon: https://github.com/strobel/procyon
 * 4. Fernflower: JetBrains decompiler
 * 5. Bytecode Viewer: GUI for multiple decompilers
 * 
 * Steps to decompile:
 * 1. Compile: javac DecompileClass.java
 * 2. Run decompiler: cfr DecompileClass.class
 *    or open DecompileClass.class in JD-GUI
 */

public class DecompileClass {
    
    private int id;
    private String name;
    private static final int VERSION = 1;
    
    public DecompileClass(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getInfo() {
        return "DecompileClass{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", version=" + VERSION +
                '}';
    }
    
    @Override
    public String toString() {
        return getInfo();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Decompilation Example ===\n");
        
        DecompileClass obj1 = new DecompileClass(1, "Alice");
        DecompileClass obj2 = new DecompileClass(2, "Bob");
        
        obj1.display();
        obj2.display();
        
        System.out.println("\nObject details:");
        System.out.println(obj1);
        System.out.println(obj2);
        
        // Modify objects
        obj1.setName("Alicia");
        obj1.setId(10);
        System.out.println("\nAfter modification:");
        System.out.println(obj1);
        
        System.out.println("\n=== Decompilation Process ===");
        System.out.println("1. Java Source Code -> Compiled to .class file");
        System.out.println("2. .class file contains bytecode + metadata");
        System.out.println("3. Decompilers reverse this process");
        System.out.println("4. Bytecode is more informative than source after optimization");
        System.out.println("\nDecompiled code may differ from original source because:");
        System.out.println("- Variable names are often lost");
        System.out.println("- Comments are not preserved");
        System.out.println("- Optimizations may restructure code");
        System.out.println("- Anonymous classes show internal names");
    }
}
