import axios from 'axios';

const REST_API_BASE_URL = "http://localhost:8080/user";

export const addComment = (user) => axios.post(REST_API_BASE_URL,user);
export const getUser = () => axios.get(REST_API_BASE_URL);
export const updateUser = (userId, user) => axios.put(REST_API_BASE_URL + '/' + userId, user)
export const getUserById = (id) => axios.get(`${REST_API_BASE_URL}/${id}`);
export const deleteUser = (userId) => axios.delete(REST_API_BASE_URL + '/' + userId);