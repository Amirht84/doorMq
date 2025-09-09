package com.eslab.sensors;

public abstract class Reader {
    Object _data;
    boolean _notifier;
    byte[] _payload;
    public Reader() {
        _notifier = false;
    }
    public Reader put_payload(byte[] payload){
        _payload = payload;
        return this;
    }
    protected abstract Object parse_payload(byte[] Payload);
    public Reader read_bytes(byte[] Payload){
        _data = parse_payload(Payload);
        _notifier = true;
        return this;
    }
    public Object get_data() {
        _notifier = false;
        return _data;
    }
    public boolean is_notified(){
        return _notifier;
    }

}