#!/bin/sh
export REVAMP=~/amp/
export DYLD_LIBRARY_PATH=$DYLD_LIBRARY_PATH:/usr/local/lib/
java -cp ~/amp/target/revamp-1.0-SNAPSHOT-jar-with-dependencies.jar:build/libs/guava-1.0.jar edu.utexas.cs.revamp.Driver  -src-dir `pwd`/tmp/sootInput -out-dir `pwd`/tmp/sootOutput -orig-adt com.google.common.collect.SingletonImmutableMap -new-adt com.google.common.collect.SingletonImmutableMapNew -new-fields singleKey,singleValue -jarpath `pwd`/tmp/sootOutput/guava-1.0.jar
