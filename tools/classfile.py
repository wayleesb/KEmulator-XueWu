"""Small read-only class-file inventory used to verify the recovered binary ABI."""
import struct

def inspect(data):
    at=8
    def u2():
        nonlocal at
        value=struct.unpack_from('>H',data,at)[0];at+=2;return value
    count=u2();pool={};i=1
    while i<count:
        tag=data[at];at+=1
        if tag==1:
            size=u2();pool[i]=data[at:at+size].decode('utf-8',errors='replace');at+=size
        elif tag in (3,4):pool[i]={'tag':tag,'bits':data[at:at+4].hex()};at+=4
        elif tag in (5,6):pool[i]={'tag':tag,'bits':data[at:at+8].hex()};at+=8;i+=1
        elif tag in (7,8,16,19,20):pool[i]=u2()
        elif tag in (9,10,11,12,17,18):at+=4
        elif tag==15:at+=3
        else:raise ValueError(('constant pool tag',tag))
        i+=1
    access=u2();name=pool[pool[u2()]];parent=u2();parent=pool[pool[parent]] if parent else None
    interfaces=[pool[pool[u2()]] for _ in range(u2())]
    members={};constants={}
    for kind in ('fields','methods'):
        found={}
        for _ in range(u2()):
            flags,n,d=u2(),u2(),u2();signature=pool[n]+':'+pool[d];found[signature]=flags
            for _ in range(u2()):
                attr=pool[u2()];size=struct.unpack_from('>I',data,at)[0];at+=4
                if kind=='fields' and attr=='ConstantValue':
                    value=pool[struct.unpack_from('>H',data,at)[0]]
                    constants[signature]=pool[value] if isinstance(value,int) else value
                at+=size
        members[kind]=found
    return dict(name=name,parent=parent,access=access,interfaces=interfaces,version=struct.unpack_from('>HH',data,4),constants=constants,**members)
