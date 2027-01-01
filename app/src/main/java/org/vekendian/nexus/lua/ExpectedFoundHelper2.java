package org.vekendian.nexus.lua;

/**
 * Monitor shared between the bytecode loader and the "invalid header" dialog: holds the header
 * error text, which the dialog clears when the user chooses to load the script anyway.
 */
public class ExpectedFoundHelper2 {

    String text;
}
