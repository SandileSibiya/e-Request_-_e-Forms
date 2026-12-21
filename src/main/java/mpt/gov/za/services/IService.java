/*
Author: Sibiya SE
Date: 20 December 2026
 */

package mpt.gov.za.services;

public interface IService <T, ID> {
    T create(T t);
    T read(ID id);
    T update(T t);
    T delete(ID id);
}