package com.eslab.sensors;

import java.nio.ByteOrder;
import java.nio.ByteBuffer;

public class NfcReader extends Reader {
    // in this class here the type of {Object Data} must be int
    @Override
    protected Object parse_payload(byte[] Payload){
        return ByteBuffer.wrap(Payload).order(ByteOrder.LITTLE_ENDIAN).getInt();
    }
    public static NfcReader create(){
        return new NfcReader();
    }
}