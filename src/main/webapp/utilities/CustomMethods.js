export const toSnakeCase = (str) => {
    const strAfterConversion = str && str
        .match(/[A-Z]{2,}(?=[A-Z][a-z]+[0-9]*|\b)|[A-Z]?[a-z]+[0-9]*|[A-Z]|[0-9]+/g)
        .map(x => x.toLowerCase())
        .join('_')

    return strAfterConversion;
}

export const Varient = (value) => {
    // console.log(value);
    if (value <= 20) {
        return "danger";
    } else if (value > 20 && value <= 69) {
        return "warning";
    } else if (value >= 70 && value <= 99) {
        return "info";
    } else if (value === 100) {
        return "success";
    } else {
        return "success";
    }
};

export const debounce = (func, delay) => {
    let timeoutId;
    return function (...args) {
        if (timeoutId) {
            clearTimeout(timeoutId);
        }
        timeoutId = setTimeout(() => {
            func(...args);
        }, delay);
    };
};