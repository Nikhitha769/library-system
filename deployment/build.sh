#!/bin/bash

echo "Building Library Management System..."
echo

# Create directories
mkdir -p bin dist logs

# Compile Java files
echo "Compiling Java files..."
javac -d bin -cp "src/main/java" src/main/java/library/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"

# Create manifest file
echo "Creating manifest file..."
echo "Main-Class: library.Main" > manifest.mf
echo "Class-Path: ." >> manifest.mf

# Create JAR file
echo "Creating JAR file..."
jar cvfm dist/LibraryManagementSystem.jar manifest.mf -C bin .

if [ $? -ne 0 ]; then
    echo "JAR creation failed!"
    exit 1
fi

# Copy resources and data
echo "Copying resources and data files..."
cp -r src/resources dist/
cp -r data dist/

# Create run script
echo "Creating run script..."
cat > dist/run.sh << 'EOF'
#!/bin/bash
echo "Starting Library Management System..."
java -jar LibraryManagementSystem.jar
EOF

chmod +x dist/run.sh

# Clean up
rm manifest.mf

echo
echo "Build completed successfully!"
echo "JAR file: dist/LibraryManagementSystem.jar"
echo "Run script: dist/run.sh"
echo
